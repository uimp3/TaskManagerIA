package com.languageiaapp.dev.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TaskStatus {
	PENDING("pending"),
	COMPLETED("completed");

	private final String jsonValue;

	TaskStatus(String jsonValue) {
		this.jsonValue = jsonValue;
	}

	@JsonValue
	public String toJson() {
		return jsonValue;
	}

	@JsonCreator
	public static TaskStatus fromJson(String value) {
		if (value == null || value.isBlank()) {
			return PENDING;
		}
		switch (value.trim().toLowerCase()) {
			case "pending":
				return PENDING;
			case "completed":
				return COMPLETED;
			default:
				throw new IllegalArgumentException("status inválido: " + value);
		}
	}
}

