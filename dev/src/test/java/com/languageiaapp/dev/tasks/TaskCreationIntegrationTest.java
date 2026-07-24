package com.languageiaapp.dev.tasks;

import com.languageiaapp.dev.config.TestcontainersConfig;
import com.languageiaapp.dev.dto.CreateTaskRequest;
import com.languageiaapp.dev.enums.TaskPriority;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.languageiaapp.dev.repository.TaskRepository;
import com.languageiaapp.dev.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@SpringBootTest
@Import(TestcontainersConfig.class)
class TaskCreationIntegrationTest {

	@Autowired
	private WebApplicationContext webApplicationContext;

	@Autowired
	private TaskRepository taskRepository;

	@Autowired
	private UserRepository userRepository;

	@BeforeEach
	void cleanDb() {
		// Limpieza para evitar contaminación entre tests.
		taskRepository.deleteAll();
		userRepository.deleteAll();
	}

	@Test
	void whenAuthenticatedAndValidRequest_thenCreatesTask() throws Exception {
		CreateTaskRequest request = new CreateTaskRequest(
				"Comprar leche",
				"Ir a la tienda del barrio",
				TaskPriority.HIGH,
				LocalDate.parse("2026-03-30")
		);

		String json = """
				{
				  "title": "Comprar leche",
				  "description": "Ir a la tienda del barrio",
				  "priority": "high",
				  "dueDate": "2026-03-30"
				}
				""";

		MockMvc mockMvc = webAppContextSetup(webApplicationContext).build();
		mockMvc.perform(post("/tasks")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").isNumber())
				.andExpect(jsonPath("$.title").value("Comprar leche"))
				.andExpect(jsonPath("$.description").value("Ir a la tienda del barrio"))
				.andExpect(jsonPath("$.priority").value("high"))
				.andExpect(jsonPath("$.status").value("pending"))
				.andExpect(jsonPath("$.dueDate").value("2026-03-30"));
	}

	@Test
	void whenTitleIsBlank_thenReturns400() throws Exception {
		String json = """
				{
				  "title": "   "
				}
				""";

		MockMvc mockMvc = webAppContextSetup(webApplicationContext).build();
		mockMvc.perform(post("/tasks")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message").value("Solicitud inválida"));
	}
}

