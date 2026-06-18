package com.ktdsuniversity.edu.domain.faq.vo.request;

import jakarta.validation.constraints.NotBlank;


public class FaqUpdateVO {
	
	private String fqId;
	@NotBlank
	private String fqQuestion;
	@NotBlank
	private String fqAnswer;
	
	private String envId;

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

	public String getEnvId() {
		return this.envId;
	}

	public void setEnvId(String envId) {
		this.envId = envId;
	}
	
	
	

}
