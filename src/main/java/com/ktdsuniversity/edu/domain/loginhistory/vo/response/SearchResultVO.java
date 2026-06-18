package com.ktdsuniversity.edu.domain.loginhistory.vo.response;

import java.util.List;

import com.ktdsuniversity.edu.domain.loginhistory.vo.request.LoginHistorySearchVO;

public class SearchResultVO {

	private List<LoginHistoryListVO> list;

	private LoginHistorySearchVO pagination;

	public SearchResultVO(List<LoginHistoryListVO> list, LoginHistorySearchVO pagination) {
		this.list = list;
		this.pagination = pagination;
	}

	public List<LoginHistoryListVO> getList() {
		return list;
	}

	public void setList(List<LoginHistoryListVO> list) {
		this.list = list;
	}

	public LoginHistorySearchVO getPagination() {
		return pagination;
	}

	public void setPagination(LoginHistorySearchVO pagination) {
		this.pagination = pagination;
	}

}
