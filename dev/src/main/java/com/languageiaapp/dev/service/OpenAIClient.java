package com.languageiaapp.dev.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Component
public class OpenAIClient {

    private static final Logger log = LoggerFactory.getLogger(OpenAIClient.class);
    private static final String OPENAI_URL = "https://api.openai.com/v1/chat/completions";
    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper mapper = new ObjectMapper();

    public List<String> extractSubtaskTitles(String description) {
        String apiKey = System.getenv("OPENAI_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            log.debug("OPENAI_API_KEY not set - skipping AI call");
            return List.of();
        }

        try {
            String prompt = "Act as a software development assistant specialized in task decomposition. Given the following task description, Your goal: Analyze the provided description and break it down into atomic, clear, and brief subtasks (strings) that capture actionable steps. Each element in the list must be a simple String representing a single action. Example output: [\"Buy milk\", \"Go to store\"]\n\nthis is the task Description: \"" + description + "\"\n\nOnly output valid JSON array of strings.";

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);

            ObjectNode rootNode = mapper.createObjectNode();
            rootNode.put("model", "gpt-3.5-turbo");
            ArrayNode messages = mapper.createArrayNode();
            ObjectNode systemMsg = mapper.createObjectNode();
            systemMsg.put("role", "system");
            systemMsg.put("content", "You are a helpful assistant that extracts concise subtask titles.");
            ObjectNode userMsg = mapper.createObjectNode();
            userMsg.put("role", "user");
            userMsg.put("content", prompt);
            messages.add(systemMsg);
            messages.add(userMsg);
            rootNode.set("messages", messages);
            rootNode.put("max_tokens", 200);
            rootNode.put("temperature", 0.2);

            String body = mapper.writeValueAsString(rootNode);

            HttpEntity<String> request = new HttpEntity<>(body, headers);
            ResponseEntity<String> resp = restTemplate.postForEntity(OPENAI_URL, request, String.class);
            if (!resp.getStatusCode().is2xxSuccessful() || resp.getBody() == null) {
                log.warn("OpenAI call failed: status={} body={}", resp.getStatusCode().value(), resp.getBody());
                return List.of();
            }

            String respBody = resp.getBody();
            log.debug("OpenAI raw response: {}", respBody);

            JsonNode root = mapper.readTree(respBody);
            JsonNode content = root.path("choices").get(0).path("message").path("content");
            if (content.isMissingNode()) {
                log.warn("OpenAI response missing content field");
                return List.of();
            }

            String text = content.asText().trim();

            // Try to parse content as JSON array directly
            List<String> parsed = tryParseJsonArray(text);
            if (!parsed.isEmpty()) {
                return parsed;
            }

            // If direct parse failed, try cleaning common wrappers (markdown/code fences) and parse again
            String cleaned = text.replaceAll("(?s)```.*?```", "").trim(); // remove code fences
            parsed = tryParseJsonArray(cleaned);
            if (!parsed.isEmpty()) {
                return parsed;
            }

            // Try to extract first JSON array substring if present
            int firstBracket = text.indexOf('[');
            int lastBracket = text.lastIndexOf(']');
            if (firstBracket >= 0 && lastBracket > firstBracket) {
                String candidate = text.substring(firstBracket, lastBracket + 1);
                parsed = tryParseJsonArray(candidate);
                if (!parsed.isEmpty()) {
                    return parsed;
                }
            }

            // Fallback: split by lines and bullets
            String[] lines = cleaned.split("[\\r\\n]+");
            List<String> out = new ArrayList<>();
            for (String line : lines) {
                String cleanedLine = line.replaceAll("^[\\-\\*\\d\\.)\\s]+", "").trim();
                if (!cleanedLine.isEmpty()) {
                    out.add(cleanedLine);
                }
            }
            return out;

        } catch (Exception e) {
            log.warn("Exception while calling OpenAI: {}", e.getMessage());
            log.debug("OpenAI exception", e);
            return List.of();
        }
    }

    private List<String> tryParseJsonArray(String text) {
        try {
            JsonNode arr = mapper.readTree(text);
            if (arr.isArray()) {
                List<String> result = new ArrayList<>();
                for (JsonNode n : arr) {
                    if (n.isTextual()) {
                        String s = n.asText().trim();
                        if (!s.isEmpty()) {
                            result.add(s);
                        }
                    }
                }
                return result;
            }
        } catch (Exception e) {
            // ignore - caller will try other strategies
            log.debug("Failed to parse JSON array candidate: {}", e.getMessage());
        }
        return List.of();
    }
}
