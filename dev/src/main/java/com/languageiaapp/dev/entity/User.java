package com.languageiaapp.dev.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "users")
public class User {

	@Id
	@Column(nullable = false)
	private UUID id;

	@Column(nullable = false, unique = true, length = 320)
	private String email;

	protected User() {
		// JPA
	}

	public User(UUID id, String email) {
		this.id = id;
		this.email = email;
	}

	public UUID getId() {
		return id;
	}

	public String getEmail() {
		return email;
	}
}

