package com.languageiaapp.dev.mapper;

import com.languageiaapp.dev.dto.TaskResponse;
import com.languageiaapp.dev.entity.Task;

public final class TaskMapper {

	private TaskMapper() {
	}

	public static TaskResponse toResponse(Task task) {
		return new TaskResponse(
				task.getId(),
				task.getTitle(),
				task.getDescription(),
				task.getPriority(),
				task.getStatus(),
				task.getDueDate(),
				task.getCreatedAt()
		);
	}
}
