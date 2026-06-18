package com.ktdsuniversity.edu.domain.survey.option.dao;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.survey.option.vo.SurveyOptionVO;

@Mapper
public interface SurveyOptionDao {

	int insertNewSurveyOption(SurveyOptionVO option);
	
	int deleteOptionBySvId(String svId);

}
