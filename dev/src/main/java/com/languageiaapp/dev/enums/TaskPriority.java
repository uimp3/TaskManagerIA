package com.languageiaapp.dev.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TaskPriority {
	NONE("none"),
	LOW("low"),
	MEDIUM("medium"),
	HIGH("high");

	private final String jsonValue;

	TaskPriority(String jsonValue) {
		this.jsonValue = jsonValue;
	}

	@JsonValue
	public String toJson() {
		return jsonValue;
	}

	@JsonCreator
	public static TaskPriority fromJson(String value) {
		if (value == null || value.isBlank()) {
			return NONE;
		}
		switch (value.trim().toLowerCase()) {
			case "none":
				return NONE;
			case "low":
				return LOW;
			case "medium":
				return MEDIUM;
			case "high":
				return HIGH;
			default:
				throw new IllegalArgumentException("priority inválida: " + value);
		}
	}
}

