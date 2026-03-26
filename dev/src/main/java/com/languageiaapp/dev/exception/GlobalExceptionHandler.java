package com.languageiaapp.dev.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.http.converter.HttpMessageNotReadableException;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(UnauthorizedException.class)
	public ResponseEntity<ApiErrorResponse> handleUnauthorized(UnauthorizedException ex, HttpServletRequest request) {
		ApiErrorResponse body = new ApiErrorResponse(
				HttpStatus.UNAUTHORIZED.value(),
				ex.getMessage(),
				List.of()
		);
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(body);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
		List<String> errors = ex.getBindingResult().getFieldErrors().stream()
				.map(GlobalExceptionHandler::formatFieldError)
				.toList();

		ApiErrorResponse body = new ApiErrorResponse(
				HttpStatus.BAD_REQUEST.value(),
				"Solicitud inválida",
				errors
		);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ApiErrorResponse> handleBadJson(HttpMessageNotReadableException ex) {
		ApiErrorResponse body = new ApiErrorResponse(
				HttpStatus.BAD_REQUEST.value(),
				"Solicitud inválida",
				List.of(ex.getMostSpecificCause().getMessage())
		);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ApiErrorResponse> handleIllegalArgument(IllegalArgumentException ex) {
		ApiErrorResponse body = new ApiErrorResponse(
				HttpStatus.BAD_REQUEST.value(),
				"Solicitud inválida",
				List.of(ex.getMessage())
		);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
	}

	private static String formatFieldError(FieldError err) {
		if (err == null) return "Error de validación";
		return err.getField() + ": " + err.getDefaultMessage();
	}
}

