package com.vcube.VcubeNaukriPortal.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(DuplicateApplicationException.class)
	public ResponseEntity<?> handleDuplicateException(DuplicateApplicationException ex) {
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
}
