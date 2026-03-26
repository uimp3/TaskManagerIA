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
import java.util.List;
import java.util.UUID;

@Service
public class TaskService {

	private final TaskRepository taskRepository;
	private final UserRepository userRepository;
	private final FixedUserContext fixedUserContext;

	public TaskService(TaskRepository taskRepository, UserRepository userRepository, FixedUserContext fixedUserContext) {
		this.taskRepository = taskRepository;
		this.userRepository = userRepository;
		this.fixedUserContext = fixedUserContext;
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
}

