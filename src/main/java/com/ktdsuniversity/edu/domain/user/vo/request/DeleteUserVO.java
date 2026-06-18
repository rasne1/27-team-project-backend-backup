package com.ktdsuniversity.edu.domain.user.vo.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class DeleteUserVO {
	private String usrPkId;
	private String usrDelId;
	private String usrId;
	@NotBlank(message = "삭제 사유를 입력하세요.")
	@Size(max = 100, message = "삭제 사유는 100자 이하로 입력하세요.")
	private String usrDelReason;
	private String usrModifyId;

	public String getUsrModifyId() {
		return this.usrModifyId;
	}

	public void setUsrModifyId(String usrModifyId) {
		this.usrModifyId = usrModifyId;
	}

	public String getUsrPkId() {
		return this.usrPkId;
	}

	public void setUsrPkId(String usrPkId) {
		this.usrPkId = usrPkId;
	}

	public String getUsrDelId() {
		return this.usrDelId;
	}

	public void setUsrDelId(String usrDelId) {
		this.usrDelId = usrDelId;
	}

	public String getUsrId() {
		return this.usrId;
	}

	public void setUsrId(String usrId) {
		this.usrId = usrId;
	}

	public String getUsrDelReason() {
		return this.usrDelReason;
	}

	public void setUsrDelReason(String usrDelReason) {
		this.usrDelReason = usrDelReason;
	}

}
