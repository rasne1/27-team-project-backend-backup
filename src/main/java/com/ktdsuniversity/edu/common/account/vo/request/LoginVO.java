package com.ktdsuniversity.edu.common.account.vo.request;

import jakarta.validation.constraints.NotBlank;

public class LoginVO {

	@NotBlank
	private String usrId;
	@NotBlank
	private String usrPassword;
	
	public String getUsrId() {
		return usrId;
	}
	
	public void setUsrId(String usrId) {
		this.usrId = usrId;
	}
	
	public String getUsrPassword() {
		return usrPassword;
	}
	
	public void setUsrPassword(String usrPassword) {
		this.usrPassword = usrPassword;
	}
	
}
