package com.ktdsuniversity.edu.domain.survey.form.vo.response;

import java.util.List;

public class SurveyFormPartVO {

	private String sectionId;
	private String title;
	private int sectionOrder;
	private List<SurveyFormQuestionVO> questions;

	public String getSectionId() {
		return sectionId;
	}

	public void setSectionId(String sectionId) {
		this.sectionId = sectionId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getSectionOrder() {
		return sectionOrder;
	}

	public void setSectionOrder(int sectionOrder) {
		this.sectionOrder = sectionOrder;
	}

	public List<SurveyFormQuestionVO> getQuestions() {
		return questions;
	}

	public void setQuestions(List<SurveyFormQuestionVO> questions) {
		this.questions = questions;
	}

}
