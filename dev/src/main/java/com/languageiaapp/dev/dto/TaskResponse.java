package com.languageiaapp.dev.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.languageiaapp.dev.enums.TaskPriority;
import com.languageiaapp.dev.enums.TaskStatus;

import java.time.Instant;
import java.time.LocalDate;

public record TaskResponse(
		Long id,
		String title,
		String description,
		TaskPriority priority,
		TaskStatus status,
		@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd") LocalDate dueDate,
		Instant createdAt
) {
}

