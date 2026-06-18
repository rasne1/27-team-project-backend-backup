package com.ktdsuniversity.edu.domain.user.vo.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UpdateMyInfoVO {
	private String usrId;

	@NotBlank(message = "회원명을 입력하세요.")
	@Size(max = 50, message = "회원명은 50자 이하로 입력하세요.")
	private String usrName;

	@NotBlank(message = "회사명을 입력하세요.")
	@Size(max = 100, message = "회사명은 100자 이하로 입력하세요.")
	private String usrCompanyName;

	private String usrModifyName;

	public String getUsrId() {
		return this.usrId;
	}

	public void setUsrId(String usrId) {
		this.usrId = usrId;
	}

	public String getUsrName() {
		return this.usrName;
	}

	public void setUsrName(String usrName) {
		this.usrName = usrName;
	}

	public String getUsrCompanyName() {
		return this.usrCompanyName;
	}

	public void setUsrCompanyName(String usrCompanyName) {
		this.usrCompanyName = usrCompanyName;
	}

	public String getUsrModifyName() {
		return this.usrModifyName;
	}

	public void setUsrModifyName(String usrModifyName) {
		this.usrModifyName = usrModifyName;
	}
}