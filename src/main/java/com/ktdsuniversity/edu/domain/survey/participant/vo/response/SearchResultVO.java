package com.ktdsuniversity.edu.domain.survey.participant.vo.response;

import java.util.List;

import com.ktdsuniversity.edu.domain.survey.participant.vo.SurveyParticipantVO;

public class SearchResultVO {
	private List<SurveyParticipantVO> result;

	public List<SurveyParticipantVO> getResult() {
		return result;
	}

	public void setResult(List<SurveyParticipantVO> result) {
		this.result = result;
	}
}
