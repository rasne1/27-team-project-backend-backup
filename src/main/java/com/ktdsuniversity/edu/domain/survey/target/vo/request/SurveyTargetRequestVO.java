package com.ktdsuniversity.edu.domain.survey.target.vo.request;

import java.util.List;

import com.ktdsuniversity.edu.domain.survey.target.vo.TargetVO;


public class SurveyTargetRequestVO {

	private String svId;
    private List<TargetVO> targetUsers;
	public String getSvId() {
		return svId;
	}
	public void setSvId(String svId) {
		this.svId = svId;
	}
	public List<TargetVO> getTargetUsers() {
		return targetUsers;
	}
	public void setTargetUsers(List<TargetVO> targetUsers) {
		this.targetUsers = targetUsers;
	}

}
