package com.ktdsuniversity.edu.domain.loginhistory.vo.response;

import java.time.LocalDateTime;

import com.ktdsuniversity.edu.utils.excel.annotation.ExcelColumn;

public class LoginHistoryListVO {

	@ExcelColumn(headerName = "순번", order = 1)
	private int rnum;

	@ExcelColumn(headerName = "시도 유형", order = 2)
	private String lhUserType;

	@ExcelColumn(headerName = "회사 명", order = 3)
	private String companyName;

	@ExcelColumn(headerName = "시도 아이디", order = 4)
	private String lhAttemptId;

	@ExcelColumn(headerName = "접속 IP", order = 5)
	private String ipIp;

	@ExcelColumn(headerName = "로그인 일시", order = 6)
	private LocalDateTime lhLoginDate;

	@ExcelColumn(headerName = "결과", order = 7)
	private String lhLoginResult;

	public int getRnum() {
		return rnum;
	}

	public void setRnum(int rnum) {
		this.rnum = rnum;
	}

	public String getLhUserType() {
		return lhUserType;
	}

	public void setLhUserType(String lhUserType) {
		this.lhUserType = lhUserType;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getLhAttemptId() {
		return lhAttemptId;
	}

	public void setLhAttemptId(String lhAttemptId) {
		this.lhAttemptId = lhAttemptId;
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

}
