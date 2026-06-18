package com.ktdsuniversity.edu.domain.survey.result.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.survey.result.vo.SurveyStatVO;
import com.ktdsuniversity.edu.domain.survey.result.vo.SurveyTextAnswerVO;

@Mapper
public interface SurveyResultDao {
	
	List<SurveyStatVO> selectSurveyStat(String svId);
    List<SurveyTextAnswerVO> selectSurveyTextAnswer(String svId);
}
