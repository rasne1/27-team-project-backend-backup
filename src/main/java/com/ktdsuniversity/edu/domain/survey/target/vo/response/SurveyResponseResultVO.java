package com.ktdsuniversity.edu.domain.survey.target.vo.response;

import java.util.List;

public class SurveyResponseResultVO {

	private String svId;
	private String svTitle;
	private String svSubTitle;
	private String svOverview;
	private String responseStatus;
	private String submitDate;
	private String surveyPeriod;

	private int totalQuestionCount;
	private int answeredQuestionCount;

	private List<SurveyResponsePartVO> parts;

	public String getSvId() {
		return svId;
	}

	public void setSvId(String svId) {
		this.svId = svId;
	}

	public String getSvTitle() {
		return svTitle;
	}

	public void setSvTitle(String svTitle) {
		this.svTitle = svTitle;
	}

	public String getSvSubTitle() {
		return svSubTitle;
	}

	public void setSvSubTitle(String svSubTitle) {
		this.svSubTitle = svSubTitle;
	}

	public String getSvOverview() {
		return svOverview;
	}

	public void setSvOverview(String svOverview) {
		this.svOverview = svOverview;
	}

	public String getResponseStatus() {
		return responseStatus;
	}

	public void setResponseStatus(String responseStatus) {
		this.responseStatus = responseStatus;
	}

	public String getSubmitDate() {
		return submitDate;
	}

	public void setSubmitDate(String submitDate) {
		this.submitDate = submitDate;
	}

	public String getSurveyPeriod() {
		return surveyPeriod;
	}

	public void setSurveyPeriod(String surveyPeriod) {
		this.surveyPeriod = surveyPeriod;
	}

	public int getTotalQuestionCount() {
		return totalQuestionCount;
	}

	public void setTotalQuestionCount(int totalQuestionCount) {
		this.totalQuestionCount = totalQuestionCount;
	}

	public int getAnsweredQuestionCount() {
		return answeredQuestionCount;
	}

	public void setAnsweredQuestionCount(int answeredQuestionCount) {
		this.answeredQuestionCount = answeredQuestionCount;
	}

	public List<SurveyResponsePartVO> getParts() {
		return parts;
	}

	public void setParts(List<SurveyResponsePartVO> parts) {
		this.parts = parts;
	}

}
