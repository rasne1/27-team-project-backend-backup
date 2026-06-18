package com.ktdsuniversity.edu.domain.survey.question.vo;

import java.util.List;

import com.ktdsuniversity.edu.domain.survey.option.vo.SurveyOptionVO;

public class SurveyQuestionVO {

	private String qstId;
	private int qstOrder;
	private String qstContent;
	private String envId;
	private String qstRequired;
	private String svId;
	private String ptId;
	private List<SurveyOptionVO> options;
	
	public List<SurveyOptionVO> getOptions() {
		return options;
	}
	public void setOptions(List<SurveyOptionVO> options) {
		this.options = options;
	}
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
	public String getEnvId() {
		return envId;
	}
	public void setEnvId(String envId) {
		this.envId = envId;
	}
	public String getQstRequired() {
		return qstRequired;
	}
	public void setQstRequired(String qstRequired) {
		this.qstRequired = qstRequired;
	}
	public String getSvId() {
		return svId;
	}
	public void setSvId(String svId) {
		this.svId = svId;
	}
	public String getPtId() {
		return ptId;
	}
	public void setPtId(String ptId) {
		this.ptId = ptId;
	}

	

}