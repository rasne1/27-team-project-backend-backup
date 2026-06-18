package com.ktdsuniversity.edu.domain.faq.vo.request;

import com.ktdsuniversity.edu.common.pagination.vo.PaginationVO;

public class FaqSearchVO extends PaginationVO  {

	
	private String fqId;
	private String fqQuestion;
	private String fqAnswer;
	private String fqDisplayYn;
	private String envId;
	
	public String getFqId() {
		return fqId;
	}
	public void setFqId(String fqId) {
		this.fqId = fqId;
	}
	public String getFqQuestion() {
		return fqQuestion;
	}
	public void setFqQuestion(String fqQuestion) {
		this.fqQuestion = fqQuestion;
	}
	public String getFqAnswer() {
		return fqAnswer;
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
	public String getEnvId() {
		return envId;
	}
	public void setEnvId(String envId) {
		this.envId = envId;
	}
	
	
	
}
