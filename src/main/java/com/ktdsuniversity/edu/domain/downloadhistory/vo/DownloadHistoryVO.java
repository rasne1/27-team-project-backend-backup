package com.ktdsuniversity.edu.domain.downloadhistory.vo;

import com.ktdsuniversity.edu.common.pagination.vo.PaginationVO;

import jakarta.validation.constraints.NotEmpty;

public class DownloadHistoryVO extends PaginationVO {

	private String dhPkId;
	private String admPkId;
	private String admId;
	@NotEmpty
	private String dhReason;
	private String dhDownloadDate;
	private String dhType;
	private String startDate;
	private String endDate;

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

	public String getDhType() {
		return this.dhType;
	}

	public void setDhType(String dhType) {
		this.dhType = dhType;
	}

	public String getAdmId() {
		return this.admId;
	}

	public void setAdmId(String admId) {
		this.admId = admId;
	}

	public String getDhPkId() {
		return this.dhPkId;
	}

	public void setDhPkId(String dhPkId) {
		this.dhPkId = dhPkId;
	}

	public String getAdmPkId() {
		return this.admPkId;
	}

	public void setAdmPkId(String admPkId) {
		this.admPkId = admPkId;
	}

	public String getDhReason() {
		return this.dhReason;
	}

	public void setDhReason(String dhReason) {
		this.dhReason = dhReason;
	}

	public String getDhDownloadDate() {
		return this.dhDownloadDate;
	}

	public void setDhDownloadDate(String dhDownloadDate) {
		this.dhDownloadDate = dhDownloadDate;
	}

}
