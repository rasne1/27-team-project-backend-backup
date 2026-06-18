package com.ktdsuniversity.edu.domain.survey.answer.dao;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.survey.answer.vo.SurveyAnswerVO;
import com.ktdsuniversity.edu.domain.survey.answerOption.vo.SurveyAnswerOptionVO;
import com.ktdsuniversity.edu.domain.survey.submit.vo.SurveySubmitVO;

@Mapper
public interface SurveyAnswerDao {

	void insertSurveySubmit(SurveySubmitVO surveySubmitVO);

	void insertSurveyAnswer(SurveyAnswerVO surveyAnswerVO);

	void insertSurveyAnswerOption(SurveyAnswerOptionVO surveyAnswerOptionVO);

}
