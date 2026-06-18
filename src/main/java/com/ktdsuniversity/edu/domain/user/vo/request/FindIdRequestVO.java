package com.ktdsuniversity.edu.domain.user.vo.request;

import jakarta.validation.constraints.NotBlank;

public class FindIdRequestVO {

	@NotBlank
	private String usrCompanyName;
	@NotBlank
	private String usrName;
	@NotBlank
	private String usrEmail;

	public String getUsrCompanyName() {
		return usrCompanyName;
	}

	public void setUsrCompanyName(String usrCompanyName) {
		this.usrCompanyName = usrCompanyName;
	}

	public String getUsrName() {
		return usrName;
	}

	public void setUsrName(String usrName) {
		this.usrName = usrName;
	}

	public String getUsrEmail() {
		return usrEmail;
	}

	public void setUsrEmail(String usrEmail) {
		this.usrEmail = usrEmail;
	}

}
