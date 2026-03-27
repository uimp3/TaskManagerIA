package com.languageiaapp.dev.security;

import com.languageiaapp.dev.exception.UnauthorizedException;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
import java.util.UUID;

@Component
public class HeaderUserIdResolver {

	public UUID resolveUserId(HttpServletRequest request) {
		String raw = request.getHeader("X-User-Id");
		if (raw == null || raw.isBlank()) {
			throw new UnauthorizedException("No autenticado");
		}
		try {
			return UUID.fromString(raw.trim());
		} catch (IllegalArgumentException ex) {
			throw new UnauthorizedException("Token inválido");
		}
	}
}

