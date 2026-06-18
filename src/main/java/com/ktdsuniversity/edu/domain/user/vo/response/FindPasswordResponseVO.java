package com.ktdsuniversity.edu.domain.user.vo.response;

public class FindPasswordResponseVO {

	private boolean success;
	private String message;
	public FindPasswordResponseVO(boolean success, String message) {
		super();
		this.success = success;
		this.message = message;
	}
	public boolean getSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}

}
