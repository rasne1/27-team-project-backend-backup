package com.ktdsuniversity.edu.domain.survey.info.service;


import java.util.List;

import com.ktdsuniversity.edu.domain.survey.info.vo.SurveyInfoVO;
import com.ktdsuniversity.edu.domain.survey.info.vo.request.SearchListVO;
import com.ktdsuniversity.edu.domain.survey.info.vo.request.SurveyCreateVO;
import com.ktdsuniversity.edu.domain.survey.info.vo.response.SearchResultVO;

import jakarta.validation.Valid;

public interface SurveyInfoService {

	SearchResultVO findAllBoard(SearchListVO searchListVO);
	
	SurveyInfoVO findOneSurvey(String svId);

	boolean createNewSurvey(@Valid SurveyCreateVO surveyCreateVO);
	
	boolean sendSurveyEmail(String svId, boolean sendToAll, List<String> userIds);

	int findSurveySubmitCount(String svId);

	boolean updateSurveyStatus(String svId, String svStatus);

	boolean deleteOneSurvey(String svId);
	
	boolean modifyNewSurvey(@Valid SurveyCreateVO surveyCreateVO);
	
	List<SurveyInfoVO> findSurveyListForExcel(SearchListVO searchListVO);

}
