package com.ktdsuniversity.edu.domain.faq.vo;

import jakarta.validation.constraints.NotBlank;

public class FaqVO {
	
	private String fqId;
	@NotBlank(message="질문을 입력해주세요.")
	private String fqQuestion;
	@NotBlank(message="답변을 입력해주세요.")
	private String fqAnswer;
	private String fqDisplayYn;
	private String envId;
	
	
	
	public String getEnvId() {
		return this.envId;
	}
	public void setEnvId(String envId) {
		this.envId = envId;
	}
	public String getFqId() {
		return this.fqId;
	}
	public void setFqId(String fqId) {
		this.fqId = fqId;
	}
	public String getFqQuestion() {
		return this.fqQuestion;
	}
	public void setFqQuestion(String fqQuestion) {
		this.fqQuestion = fqQuestion;
	}
	public String getFqAnswer() {
		return this.fqAnswer;
	}
	public void setFqAnswer(String fqAnswer) {
		this.fqAnswer = fqAnswer;
	}
	public String getFqDisplayYn() {
		return fqDisplayYn;
	}
	public void setFqDisplayYn(String fqDisplayYn) {
		this.fqDisplayYn = fqDisplayYn;
	}
	
	
	


}
