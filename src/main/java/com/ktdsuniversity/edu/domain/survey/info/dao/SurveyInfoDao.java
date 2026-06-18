package com.ktdsuniversity.edu.domain.survey.info.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.survey.info.vo.SurveyInfoVO;
import com.ktdsuniversity.edu.domain.survey.info.vo.request.SearchListVO;
import com.ktdsuniversity.edu.domain.survey.info.vo.request.SurveyCreateVO;

import jakarta.validation.Valid;

@Mapper
public interface SurveyInfoDao {

	int selectSurveyCount(SearchListVO searchListVO);

	List<SurveyInfoVO> selectSurveyList(SearchListVO searchListVO);

	int insertNewSurveyInfo(@Valid SurveyCreateVO surveyCreateVO);

	SurveyInfoVO selectSurveyOne(String svId);
	
	int selectSurveySubmitCount(String svId);
	
	int updateSurveyStatus(String svId, String svStatus);
	
	int updateSurveyInfo(SurveyCreateVO surveyCreateVO);

	int deleteSurveyInfo(String svId);

	int deleteSurveyOptions(String svId);

	int deleteSurveyQuestions(String svId);

	int deleteSurveyParts(String svId);

	int deleteSurveyTargets(String svId);


}
