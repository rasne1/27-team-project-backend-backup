package com.ktdsuniversity.edu.domain.survey.result.service;

import java.util.List;

import com.ktdsuniversity.edu.domain.survey.result.vo.SurveyStatVO;
import com.ktdsuniversity.edu.domain.survey.result.vo.SurveyTextAnswerVO;

public interface SurveyResultService {

	List<SurveyStatVO> findSurveyStat(String svId);
	List<SurveyTextAnswerVO> findSurveyTextAnswer(String svId);
}
