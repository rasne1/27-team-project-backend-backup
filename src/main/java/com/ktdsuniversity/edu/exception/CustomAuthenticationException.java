package com.ktdsuniversity.edu.exception;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;

public class CustomAuthenticationException extends AuthenticationException{

	private static final long serialVersionUID = -3858833782951181879L;
	
	private final HttpStatus httpStatus;
	
	public CustomAuthenticationException(String msg, HttpStatus httpStatus) {
        super(msg);
        this.httpStatus = httpStatus;
    }

	public CustomAuthenticationException(String msg, Throwable cause, HttpStatus httpStatus) {
        super(msg, cause);
        this.httpStatus = httpStatus;
    }
	
	
	public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
