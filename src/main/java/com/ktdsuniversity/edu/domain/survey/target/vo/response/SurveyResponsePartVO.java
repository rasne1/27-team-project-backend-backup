package com.ktdsuniversity.edu.domain.survey.target.vo.response;

import java.util.List;

public class SurveyResponsePartVO {

	private String ptId;
	private String ptTitle;
	private int ptOrder;

	private List<SurveyResponseQuestionVO> questions;

	public String getPtId() {
		return ptId;
	}

	public void setPtId(String ptId) {
		this.ptId = ptId;
	}

	public String getPtTitle() {
		return ptTitle;
	}

	public void setPtTitle(String ptTitle) {
		this.ptTitle = ptTitle;
	}

	public int getPtOrder() {
		return ptOrder;
	}

	public void setPtOrder(int ptOrder) {
		this.ptOrder = ptOrder;
	}

	public List<SurveyResponseQuestionVO> getQuestions() {
		return questions;
	}

	public void setQuestions(List<SurveyResponseQuestionVO> questions) {
		this.questions = questions;
	}

}
