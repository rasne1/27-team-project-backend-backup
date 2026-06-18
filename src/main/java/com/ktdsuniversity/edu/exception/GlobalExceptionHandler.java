package com.ktdsuniversity.edu.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(value = ApiException.class)
	public ResponseEntity<ResponseDTO> handleApiException(ApiException ae) {
		int status = ae.getErrorStatus();
		Object errorMessage = ae.getError();

		return ResponseEntity.ok(new ResponseDTO(status, errorMessage));
	}

	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<ResponseDTO> handleAccessDeniedException(AccessDeniedException e) {

		Map<String, Object> responseBody = new HashMap<>();
		responseBody.put("message", "해당 메뉴나 기능을 이용할 권한이 없습니다.");

		return ResponseEntity.ok(new ResponseDTO(HttpStatus.FORBIDDEN.value(), responseBody));
	}

	@ExceptionHandler(value = CustomAuthenticationException.class)
	public ResponseEntity<ResponseDTO> CustomAuthenticationException(CustomAuthenticationException e) {

		Map<String, Object> responseBody = new HashMap<>();
		responseBody.put("message", e.getMessage());

		return ResponseEntity.ok(new ResponseDTO(e.getHttpStatus().value(), responseBody));
	}

	@ExceptionHandler(value = InvalidInputException.class)
	public ResponseEntity<Map<String, Object>> InvalidInputException(InvalidInputException e) {

		Map<String, Object> body = new HashMap<>();
		body.put("message", e.getMessage());
		body.put("error", e.getError());

		return new ResponseEntity<>(body, e.getHttpStatus());
	}

	@ExceptionHandler(value = BusinessAuthenticationException.class)
	public ResponseEntity<Map<String, Object>> BusinessAuthenticationException(BusinessAuthenticationException e) {

		Map<String, Object> body = new HashMap<>();
		body.put("message", e.getMessage());

		return new ResponseEntity<>(body, e.getHttpStatus());
	}
}
