package com.ktdsuniversity.edu.domain.user.vo.request;

import jakarta.validation.constraints.NotBlank;

public class FindPasswordRequestVO {

	@NotBlank
	private String usrCompanyName;
	@NotBlank
	private String usrName;
	@NotBlank
	private String usrEmail;
	@NotBlank
	private String usrId;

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

	public String getUsrId() {
		return usrId;
	}

	public void setUsrId(String usrId) {
		this.usrId = usrId;
	}

}
