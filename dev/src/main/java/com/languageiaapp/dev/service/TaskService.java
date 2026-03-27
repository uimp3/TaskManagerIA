package com.languageiaapp.dev.service;

import com.languageiaapp.dev.dto.CreateTaskRequest;
import com.languageiaapp.dev.dto.TaskResponse;
import com.languageiaapp.dev.entity.Task;
import com.languageiaapp.dev.entity.User;
import com.languageiaapp.dev.enums.TaskPriority;
import com.languageiaapp.dev.enums.TaskStatus;
import com.languageiaapp.dev.security.FixedUserContext;
import com.languageiaapp.dev.repository.TaskRepository;
import com.languageiaapp.dev.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final FixedUserContext fixedUserContext;
    private final OpenAIClient openAIClient;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository, FixedUserContext fixedUserContext, OpenAIClient openAIClient) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.fixedUserContext = fixedUserContext;
        this.openAIClient = openAIClient;
    }

    private User getOrCreateFixedUser() {
        UUID userId = fixedUserContext.getUserId();
        return userRepository.findById(userId)
                .orElseGet(() -> userRepository.save(new User(userId, fixedUserContext.getEmail())));
    }

    @Transactional
    public TaskResponse createTask(CreateTaskRequest request) {
        User user = getOrCreateFixedUser();

        TaskPriority priority = request.priority() != null ? request.priority() : TaskPriority.NONE;
        LocalDate dueDate = request.dueDate();

        Task task = new Task(
                user,
                request.title(),
                request.description(),
                priority,
                TaskStatus.PENDING,
                dueDate
        );

        Task saved = taskRepository.save(task);

        return new TaskResponse(
                saved.getId(),
                saved.getTitle(),
                saved.getDescription(),
                saved.getPriority(),
                saved.getStatus(),
                saved.getDueDate(),
                saved.getCreatedAt()
        );
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> listTasks() {
        User user = getOrCreateFixedUser();
        return taskRepository.findByUser_IdOrderByCreatedAtDesc(user.getId())
                .stream()
                .map(saved -> new TaskResponse(
                        saved.getId(),
                        saved.getTitle(),
                        saved.getDescription(),
                        saved.getPriority(),
                        saved.getStatus(),
                        saved.getDueDate(),
                        saved.getCreatedAt()
                ))
                .toList();
    }

    @Transactional
    public List<TaskResponse> generateSubtasks(Long parentId) {
        return generateSubtasks(parentId, false);
    }

    @Transactional
    public List<TaskResponse> generateSubtasks(Long parentId, boolean useAI) {
        // Find parent; if not found, throw IllegalArgumentException
        Task parent = taskRepository.findById(parentId)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));

        String description = parent.getDescription();
        if (description == null || description.isBlank()) {
            return List.of();
        }

        List<String> titles;
        if (useAI) {
            List<String> aiResult = openAIClient.extractSubtaskTitles(description);
            titles = aiResult == null || aiResult.isEmpty() ? Arrays.stream(description.split("[\\n\\r;,;\\.]+"))
                    .map(String::trim).filter(s -> !s.isEmpty()).collect(Collectors.toList()) : aiResult;
        } else {
            titles = Arrays.stream(description.split("[\\n\\r;,;\\.]+"))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
        }

        System.out.println("Parent Task Description: " + description);
        System.out.println("Generated Titles: " + titles);

        if (titles.isEmpty()) {
            return List.of();
        }

        User user = getOrCreateFixedUser();

        List<Task> subtasks = titles.stream()
                .map(title -> new Task(user, title, null, TaskPriority.NONE, TaskStatus.PENDING, null))
                .collect(Collectors.toList());

        List<Task> saved = taskRepository.saveAll(subtasks);

        return saved.stream()
                .map(s -> new TaskResponse(
                        s.getId(),
                        s.getTitle(),
                        s.getDescription(),
                        s.getPriority(),
                        s.getStatus(),
                        s.getDueDate(),
                        s.getCreatedAt()
                ))
                .toList();
    }

    @Transactional
    public void deleteTask(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));
        taskRepository.delete(task);
    }
}

