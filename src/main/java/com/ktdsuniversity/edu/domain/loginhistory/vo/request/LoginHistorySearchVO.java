package com.ktdsuniversity.edu.domain.loginhistory.vo.request;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import com.ktdsuniversity.edu.common.pagination.vo.PaginationVO;

public class LoginHistorySearchVO extends PaginationVO {

	private String userType;
	private String keyword;
	private String result;
	private String companyName;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate loginDate;

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public String getKeyword() {
		return keyword;
	}

	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public LocalDate getLoginDate() {
		return loginDate;
	}

	public void setLoginDate(LocalDate loginDate) {
		this.loginDate = loginDate;
	}
}