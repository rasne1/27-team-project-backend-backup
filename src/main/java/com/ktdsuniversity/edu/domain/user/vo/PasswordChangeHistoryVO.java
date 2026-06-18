package com.ktdsuniversity.edu.domain.user.vo;

public class PasswordChangeHistoryVO {
	private String pchId;
	private String usrPkId;
	private String pchReason;
	private String pchDate;
	private String pchEditor;

	public String getPchEditor() {
		return this.pchEditor;
	}

	public void setPchEditor(String pchEditor) {
		this.pchEditor = pchEditor;
	}

	public String getPchId() {
		return this.pchId;
	}

	public void setPchId(String pchId) {
		this.pchId = pchId;
	}

	public String getUsrPkId() {
		return this.usrPkId;
	}

	public void setUsrPkId(String usrPkId) {
		this.usrPkId = usrPkId;
	}

	public String getPchReason() {
		return this.pchReason;
	}

	public void setPchReason(String pchReason) {
		this.pchReason = pchReason;
	}

	public String getPchDate() {
		return this.pchDate;
	}

	public void setPchDate(String pchDate) {
		this.pchDate = pchDate;
	}

}
