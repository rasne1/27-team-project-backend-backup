package com.ktdsuniversity.edu.domain.survey.part.vo;

import java.util.List;

import com.ktdsuniversity.edu.domain.survey.question.vo.SurveyQuestionVO;

public class SurveyPartVO {
	private String ptId;
	private String ptTitle;
	private int ptOrder;
	private String svId;
	private List<SurveyQuestionVO> questions;

	public String getPtId() {
		return ptId;
	}

	public void setPtId(String ptId) {
		this.ptId = ptId;
	}

	public String getSvId() {
		return svId;
	}

	public void setSvId(String svId) {
		this.svId = svId;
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

	public List<SurveyQuestionVO> getQuestions() {
		return questions;
	}

	public void setQuestions(List<SurveyQuestionVO> questions) {
		this.questions = questions;
	}

}