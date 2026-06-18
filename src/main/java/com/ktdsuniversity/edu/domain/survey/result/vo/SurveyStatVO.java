package com.ktdsuniversity.edu.domain.survey.result.vo;

public class SurveyStatVO {
	
	private String qstContent;
	private String optContent;
	private String envId;
	private int answCount;
	private String ptTitle;
	private Integer qstOrder;
	private Integer optOrder;
	private Integer ptOrder;
	
	
	public String getEnvId() {
		return envId;
	}
	public void setEnvId(String envId) {
		this.envId = envId;
	}
	public String getQstContent() {
		return qstContent;
	}
	public void setQstContent(String qstContent) {
		this.qstContent = qstContent;
	}
	public String getOptContent() {
		return optContent;
	}
	public void setOptContent(String optContent) {
		this.optContent = optContent;
	}
	public int getAnswCount() {
		return answCount;
	}
	public void setAnswCount(int answCount) {
		this.answCount = answCount;
	}
	public String getPtTitle() {
	    return ptTitle;
	}
	public void setPtTitle(String ptTitle) {
	    this.ptTitle = ptTitle;
	}
	public Integer getQstOrder() {
		return this.qstOrder;
	}
	public void setQstOrder(Integer qstOrder) {
		this.qstOrder = qstOrder;
	}
	public Integer getOptOrder() {
		return this.optOrder;
	}
	public void setOptOrder(Integer optOrder) {
		this.optOrder = optOrder;
	}
	public Integer getPtOrder() {
		return this.ptOrder;
	}
	public void setPtOrder(Integer ptOrder) {
		this.ptOrder = ptOrder;
	}
	
}
