package com.languageiaapp.dev.security;

import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Usuario fijo para la fase inicial (sin login real).
 * Permite simular el "usuario autenticado" por un user_id constante.
 */
@Component
public class FixedUserContext {

	public static final UUID FIXED_USER_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");
	public static final String FIXED_USER_EMAIL = "fixed.user@example.com";

	public UUID getUserId() {
		return FIXED_USER_ID;
	}

	public String getEmail() {
		return FIXED_USER_EMAIL;
	}
}

