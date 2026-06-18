package com.ktdsuniversity.edu.domain.loginhistory.vo;

import java.time.LocalDateTime;

public class LoginHistoryVO {

	private String lhPkId;
	private String usrPkId;
	private String admPkId;
	private String ipIp;
	private LocalDateTime lhLoginDate;
	private String lhLoginResult;
	private String lhAttemptId;
	private String lhUserType;

	public String getLhPkId() {
		return lhPkId;
	}

	public void setLhPkId(String lhPkId) {
		this.lhPkId = lhPkId;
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

	public String getIpIp() {
		return ipIp;
	}

	public void setIpIp(String ipIp) {
		this.ipIp = ipIp;
	}

	public LocalDateTime getLhLoginDate() {
		return lhLoginDate;
	}

	public void setLhLoginDate(LocalDateTime lhLoginDate) {
		this.lhLoginDate = lhLoginDate;
	}

	public String getLhLoginResult() {
		return lhLoginResult;
	}

	public void setLhLoginResult(String lhLoginResult) {
		this.lhLoginResult = lhLoginResult;
	}

	public String getLhAttemptId() {
		return lhAttemptId;
	}

	public void setLhAttemptId(String lhAttemptId) {
		this.lhAttemptId = lhAttemptId;
	}

	public String getLhUserType() {
		return lhUserType;
	}

	public void setLhUserType(String lhUserType) {
		this.lhUserType = lhUserType;
	}

}
