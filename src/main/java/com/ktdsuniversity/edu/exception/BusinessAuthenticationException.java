package com.ktdsuniversity.edu.exception;

import org.springframework.http.HttpStatus;

public class BusinessAuthenticationException extends RuntimeException {

	private static final long serialVersionUID = -4223938742223635853L;

	private final HttpStatus httpStatus;

	public BusinessAuthenticationException(String msg, HttpStatus httpStatus) {
		super(msg);
		this.httpStatus = httpStatus;
	}

	public BusinessAuthenticationException(String msg, Throwable cause, HttpStatus httpStatus) {
		super(msg, cause);
		this.httpStatus = httpStatus;
	}

	public HttpStatus getHttpStatus() {
		return httpStatus;
	}
}
