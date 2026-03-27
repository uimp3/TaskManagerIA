package com.languageiaapp.dev.controller;

import com.languageiaapp.dev.dto.CreateTaskRequest;
import com.languageiaapp.dev.dto.TaskResponse;
import com.languageiaapp.dev.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@CrossOrigin(origins = "http://localhost:4200")
public class TaskController {

	private final TaskService taskService;
	
	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}

	@PostMapping
	public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody CreateTaskRequest request) {
		TaskResponse response = taskService.createTask(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping
	public ResponseEntity<List<TaskResponse>> listTasks() {
		return ResponseEntity.ok(taskService.listTasks());
	}

	@PostMapping("/{id}/subtasks")
	public ResponseEntity<List<TaskResponse>> generateSubtasks(@PathVariable("id") Long id, @RequestParam(value = "ai", required = false, defaultValue = "false") boolean ai) {
		List<TaskResponse> subtasks = taskService.generateSubtasks(id, ai);
		return ResponseEntity.status(HttpStatus.CREATED).body(subtasks);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTask(@PathVariable("id") Long id) {
		taskService.deleteTask(id);
		return ResponseEntity.noContent().build();
	}
}

