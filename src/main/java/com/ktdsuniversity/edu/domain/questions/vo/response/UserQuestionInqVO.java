package com.ktdsuniversity.edu.domain.questions.vo.response;

public class UserQuestionInqVO {

	private String qnaId;
	private String qnaEnvName;
	private String qnaTitle;
	private String qnaState;
	private String qnaCreateDate;
	private String qnaUpdateDate;
	
	private int answerCount;
	
	public String getQnaId() {
		return this.qnaId;
	}
	public void setQnaId(String qnaId) {
		this.qnaId = qnaId;
	}
	public String getQnaEnvName() {
		return this.qnaEnvName;
	}
	public void setQnaEnvName(String qnaEnvName) {
		this.qnaEnvName = qnaEnvName;
	}
	public String getQnaTitle() {
		return this.qnaTitle;
	}
	public void setQnaTitle(String qnaTitle) {
		this.qnaTitle = qnaTitle;
	}
	public String getQnaState() {
		return this.qnaState;
	}
	public void setQnaState(String qnaState) {
		this.qnaState = qnaState;
	}
	public String getQnaCreateDate() {
		return this.qnaCreateDate;
	}
	public void setQnaCreateDate(String qnaCreateDate) {
		this.qnaCreateDate = qnaCreateDate;
	}
	public String getQnaUpdateDate() {
		return this.qnaUpdateDate;
	}
	public void setQnaUpdateDate(String qnaUpdateDate) {
		this.qnaUpdateDate = qnaUpdateDate;
	}
	public int getAnswerCount() {
		return this.answerCount;
	}
	public void setAnswerCount(int answerCount) {
		this.answerCount = answerCount;
	}
	
}
