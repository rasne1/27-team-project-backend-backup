package com.ktdsuniversity.edu.domain.survey.question.dao;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.survey.question.vo.SurveyQuestionVO;

@Mapper
public interface SurveyQuestionDao {

	int insertNewSurveyQuestion(SurveyQuestionVO question);
	
	int deleteQuestionBySvId(String svId);

}
