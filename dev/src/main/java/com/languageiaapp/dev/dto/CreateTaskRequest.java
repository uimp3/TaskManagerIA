package com.languageiaapp.dev.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.languageiaapp.dev.enums.TaskPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateTaskRequest(
		@NotBlank @Size(max = 120) String title,
		@Size(max = 2000) String description,
		TaskPriority priority,
		@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd") LocalDate dueDate
) {
}

