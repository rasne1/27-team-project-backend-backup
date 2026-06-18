package com.ktdsuniversity.edu.domain.user.vo.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UpdatePasswordVO {
	private String usrPkId;
	private String usrPassword;
	private String pchEditor;

	@NotBlank(message = "비밀번호 변경 사유를 입력하세요.")
	@Size(max = 100, message = "비밀번호 변경 사유는 100자 이하로 입력하세요.")
	private String pchReason;

	public String getUsrPkId() {
		return this.usrPkId;
	}

	public void setUsrPkId(String usrPkId) {
		this.usrPkId = usrPkId;
	}

	public String getUsrPassword() {
		return this.usrPassword;
	}

	public void setUsrPassword(String usrPassword) {
		this.usrPassword = usrPassword;
	}

	public String getPchEditor() {
		return this.pchEditor;
	}

	public void setPchEditor(String pchEditor) {
		this.pchEditor = pchEditor;
	}

	public String getPchReason() {
		return this.pchReason;
	}

	public void setPchReason(String pchReason) {
		this.pchReason = pchReason;
	}

}