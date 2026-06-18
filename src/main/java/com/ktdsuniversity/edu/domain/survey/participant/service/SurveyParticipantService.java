package com.ktdsuniversity.edu.domain.survey.participant.service;

import com.ktdsuniversity.edu.domain.survey.participant.vo.response.SearchResultVO;

public interface SurveyParticipantService {

	SearchResultVO findAllParticipant(String svId);

}
