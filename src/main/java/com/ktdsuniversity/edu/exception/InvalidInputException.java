package com.ktdsuniversity.edu.exception;

import org.springframework.http.HttpStatus;

public class InvalidInputException extends RuntimeException {

	private static final long serialVersionUID = 4351289216651123168L;
	private HttpStatus httpStatus;
	private Object error;

	public InvalidInputException(String msg, HttpStatus httpStatus) {
		super(msg);
		this.httpStatus = httpStatus;
	}

	public InvalidInputException(String msg, HttpStatus httpStatus, Object error) {
		super(msg);
		this.httpStatus = httpStatus;
		this.error = error;
	}

	public HttpStatus getHttpStatus() {
		return this.httpStatus;
	}

	public Object getError() {
		return this.error;
	}
}
