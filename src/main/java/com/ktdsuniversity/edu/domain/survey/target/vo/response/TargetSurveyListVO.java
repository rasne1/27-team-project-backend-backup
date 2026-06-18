package com.ktdsuniversity.edu.domain.survey.target.vo.response;

import com.ktdsuniversity.edu.domain.survey.target.vo.TargetVO;

/**
 * 게시글 검색 결과를 담고 있는 클래스. 게시글 목록 게시글 개수
 */

public class TargetSurveyListVO extends TargetVO {

	private String svTitle;
	private String svStatus;
	private String svStartDate;
	private String svEndDate;
	private String svExpectedCompletionTime;

	public String getSvTitle() {
		return svTitle;
	}

	public void setSvTitle(String svTitle) {
		this.svTitle = svTitle;
	}

	public String getSvStatus() {
		return svStatus;
	}

	public void setSvStatus(String svStatus) {
		this.svStatus = svStatus;
	}

	public String getSvStartDate() {
		return svStartDate;
	}

	public void setSvStartDate(String svStartDate) {
		this.svStartDate = svStartDate;
	}

	public String getSvEndDate() {
		return svEndDate;
	}

	public void setSvEndDate(String svEndDate) {
		this.svEndDate = svEndDate;
	}

	public String getSvExpectedCompletionTime() {
		return svExpectedCompletionTime;
	}

	public void setSvExpectedCompletionTime(String svExpectedCompletionTime) {
		this.svExpectedCompletionTime = svExpectedCompletionTime;
	}

}
