package com.ktdsuniversity.edu.domain.survey.detail.vo;

public class SurveyDetailVO {
	private String ptTitle;
    private String qstContent;
    private String envId;
    private String optContent;
    private Integer ptOrder;
    private String qstId;
    private Integer qstOrder;

    private Integer optOrder;

	public String getPtTitle() {
		return ptTitle;
	}
	public void setPtTitle(String ptTitle) {
		this.ptTitle = ptTitle;
	}
	public String getQstContent() {
		return qstContent;
	}
	public void setQstContent(String qstContent) {
		this.qstContent = qstContent;
	}
	public String getEnvId() {
		return envId;
	}
	public void setEnvId(String envId) {
		this.envId = envId;
	}
	public String getOptContent() {
		return optContent;
	}
	public void setOptContent(String optContent) {
		this.optContent = optContent;
	}
	public Integer getPtOrder() {
		return this.ptOrder;
	}
	public void setPtOrder(Integer ptOrder) {
		this.ptOrder = ptOrder;
	}
	public String getQstId() {
		return this.qstId;
	}
	public void setQstId(String qstId) {
		this.qstId = qstId;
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
	
	
    
}
