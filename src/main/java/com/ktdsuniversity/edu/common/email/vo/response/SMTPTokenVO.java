package com.ktdsuniversity.edu.common.email.vo.response;

import java.time.LocalDateTime;

public class SMTPTokenVO {

	private String smtpToken;
	private String usrPkId;
	private String admPkId;
	private LocalDateTime smtpExpireDate;
	private String smtpUseYN;

	public String getSmtpToken() {
		return smtpToken;
	}

	public void setSmtpToken(String smtpToken) {
		this.smtpToken = smtpToken;
	}

	public String getUsrPkId() {
		return usrPkId;
	}

	public void setUsrPkId(String usrPkId) {
		this.usrPkId = usrPkId;
	}

	public String getAdmPkId() {
		return admPkId;
	}

	public void setAdmPkId(String admPkId) {
		this.admPkId = admPkId;
	}

	public LocalDateTime getSmtpExpireDate() {
		return smtpExpireDate;
	}

	public void setSmtpExpireDate(LocalDateTime smtpExpireDate) {
		this.smtpExpireDate = smtpExpireDate;
	}

	public String getSmtpUseYN() {
		return smtpUseYN;
	}

	public void setSmtpUseYN(String smtpUseYN) {
		this.smtpUseYN = smtpUseYN;
	}

}
