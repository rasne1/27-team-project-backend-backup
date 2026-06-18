package com.ktdsuniversity.edu.domain.survey.form.vo.response;

import java.util.List;

public class SurveyFormQuestionVO {

	private String questionId;
	private int questionOrder;
	private String type;
	private String content;
	private String requiredYn;
	private String placeholder;

	private List<SurveyFormOptionVO> options;

	public String getQuestionId() {
		return questionId;
	}

	public void setQuestionId(String questionId) {
		this.questionId = questionId;
	}

	public int getQuestionOrder() {
		return questionOrder;
	}

	public void setQuestionOrder(int questionOrder) {
		this.questionOrder = questionOrder;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getRequiredYn() {
		return requiredYn;
	}

	public void setRequiredYn(String requiredYn) {
		this.requiredYn = requiredYn;
	}

	public String getPlaceholder() {
		return placeholder;
	}

	public void setPlaceholder(String placeholder) {
		this.placeholder = placeholder;
	}

	public List<SurveyFormOptionVO> getOptions() {
		return options;
	}

	public void setOptions(List<SurveyFormOptionVO> options) {
		this.options = options;
	}

}
