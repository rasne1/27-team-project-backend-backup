package com.ktdsuniversity.edu.domain.user.vo.request;

import com.ktdsuniversity.edu.common.pagination.vo.PaginationVO;

public class SearchVO extends PaginationVO {

	private String usrId;
	private String usrCompanyName;
	private String usrName;
	private String usrEmail;
	private String startDate;
	private String endDate;
	private String adminAccountFilter;
	private String withdrawUserFilter;

	public String getAdminAccountFilter() {
		return this.adminAccountFilter;
	}

	public void setAdminAccountFilter(String adminAccountFilter) {
		this.adminAccountFilter = adminAccountFilter;
	}

	public String getWithdrawUserFilter() {
		return this.withdrawUserFilter;
	}

	public void setWithdrawUserFilter(String withdrawUserFilter) {
		this.withdrawUserFilter = withdrawUserFilter;
	}

	public String getUsrId() {
		return this.usrId;
	}

	public void setUsrId(String usrId) {
		this.usrId = usrId;
	}

	public String getUsrCompanyName() {
		return this.usrCompanyName;
	}

	public void setUsrCompanyName(String usrCompanyName) {
		this.usrCompanyName = usrCompanyName;
	}

	public String getUsrName() {
		return this.usrName;
	}

	public void setUsrName(String usrName) {
		this.usrName = usrName;
	}

	public String getUsrEmail() {
		return this.usrEmail;
	}

	public void setUsrEmail(String usrEmail) {
		this.usrEmail = usrEmail;
	}

	public String getStartDate() {
		return this.startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return this.endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

}
