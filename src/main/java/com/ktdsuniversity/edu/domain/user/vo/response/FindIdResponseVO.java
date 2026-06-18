package com.ktdsuniversity.edu.domain.user.vo.response;

public class FindIdResponseVO {

	private boolean success;
	private String message;
	private String maskedId;

	public FindIdResponseVO(boolean success, String message, String maskedId) {
		super();
		this.success = success;
		this.message = message;
		this.maskedId = maskedId;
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

	public String getMaskedId() {
		return maskedId;
	}

	public void setMaskedId(String maskedId) {
		this.maskedId = maskedId;
	}

}
