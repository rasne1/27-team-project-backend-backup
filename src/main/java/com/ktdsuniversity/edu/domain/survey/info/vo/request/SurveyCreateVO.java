package com.ktdsuniversity.edu.domain.survey.info.vo.request;

import java.util.List;

import com.ktdsuniversity.edu.domain.survey.info.vo.SurveyInfoVO;
import com.ktdsuniversity.edu.domain.survey.part.vo.SurveyPartVO;
import com.ktdsuniversity.edu.domain.survey.question.vo.SurveyQuestionVO;

public class SurveyCreateVO {
    private SurveyInfoVO surveyInfo;
    private List<SurveyPartVO> parts;


	public List<SurveyPartVO> getParts() {
		return parts;
	}

	public void setParts(List<SurveyPartVO> parts) {
		this.parts = parts;
	}

	public SurveyInfoVO getSurveyInfo() {
		return surveyInfo;
	}

	public void setSurveyInfo(SurveyInfoVO surveyInfo) {
		this.surveyInfo = surveyInfo;
	}

}
