package com.ktdsuniversity.edu.common.vo;

import org.springframework.http.HttpStatus;

public class ResponseDTO {
	private int status = HttpStatus.OK.value();
	private Object result;

	public ResponseDTO(int status, Object result) {
		this.status = status;
		this.result = result;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public Object getResult() {
		return result;
	}

	public void setResult(Object result) {
		this.result = result;
	}
}
