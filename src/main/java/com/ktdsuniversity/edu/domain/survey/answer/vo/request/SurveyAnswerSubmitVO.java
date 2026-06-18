package com.ktdsuniversity.edu.domain.survey.answer.vo.request;

import java.util.List;

public class SurveyAnswerSubmitVO {
	private String svId;
	private String usrId;
	private List<SurveyAnswerItemVO> answers;

	public String getSvId() {
		return svId;
	}

	public void setSvId(String svId) {
		this.svId = svId;
	}

	public String getUsrId() {
		return usrId;
	}

	public void setUsrId(String usrId) {
		this.usrId = usrId;
	}

	public List<SurveyAnswerItemVO> getAnswers() {
		return answers;
	}

	public void setAnswers(List<SurveyAnswerItemVO> answers) {
		this.answers = answers;
	}

}
