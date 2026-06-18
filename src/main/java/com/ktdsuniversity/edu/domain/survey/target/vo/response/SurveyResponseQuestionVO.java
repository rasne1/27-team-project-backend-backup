package com.ktdsuniversity.edu.domain.survey.target.vo.response;

import java.util.List;

public class SurveyResponseQuestionVO {

	private String qstId;
	private int qstOrder;
	private String qstContent;
	private String qstRequired;
	private String qstType;
	private String answerText;

	private List<SurveyResponseOptionVO> options;
	private List<SurveyResponseOptionVO> selectedOptions;

	public String getQstId() {
		return qstId;
	}

	public void setQstId(String qstId) {
		this.qstId = qstId;
	}

	public int getQstOrder() {
		return qstOrder;
	}

	public void setQstOrder(int qstOrder) {
		this.qstOrder = qstOrder;
	}

	public String getQstContent() {
		return qstContent;
	}

	public void setQstContent(String qstContent) {
		this.qstContent = qstContent;
	}

	public String getQstRequired() {
		return qstRequired;
	}

	public void setQstRequired(String qstRequired) {
		this.qstRequired = qstRequired;
	}

	public String getQstType() {
		return qstType;
	}

	public void setQstType(String qstType) {
		this.qstType = qstType;
	}

	public String getAnswerText() {
		return answerText;
	}

	public void setAnswerText(String answerText) {
		this.answerText = answerText;
	}

	public List<SurveyResponseOptionVO> getOptions() {
		return options;
	}

	public void setOptions(List<SurveyResponseOptionVO> options) {
		this.options = options;
	}

	public List<SurveyResponseOptionVO> getSelectedOptions() {
		return selectedOptions;
	}

	public void setSelectedOptions(List<SurveyResponseOptionVO> selectedOptions) {
		this.selectedOptions = selectedOptions;
	}

}
