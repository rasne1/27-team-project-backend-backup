package com.ktdsuniversity.edu.domain.survey.info.vo.request;

import java.util.List;

import com.ktdsuniversity.edu.common.pagination.vo.PaginationVO;

public class SearchListVO extends PaginationVO {

	// 검색타입
	private String searchType;
	// 검색어
	private String searchKeyword;
	private String svStatus;
	private String startDate;
	private String endDate;
	private String envId;
	private List<String> envIds;

	public List<String> getEnvIds() {
		return this.envIds;
	}

	public void setEnvIds(List<String> envIds) {
		this.envIds = envIds;
	}

	public String getEnvId() {
		return this.envId;
	}

	public void setEnvId(String envId) {
		this.envId = envId;
	}

	public String getSvStatus() {
		return this.svStatus;
	}

	public void setSvStatus(String svStatus) {
		this.svStatus = svStatus;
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

	public String getSearchType() {
		return searchType;
	}

	public void setSearchType(String searchType) {
		this.searchType = searchType;
	}

	public String getSearchKeyword() {
		return searchKeyword;
	}

	public void setSearchKeyword(String searchKeyword) {
		this.searchKeyword = searchKeyword;
	}
}
