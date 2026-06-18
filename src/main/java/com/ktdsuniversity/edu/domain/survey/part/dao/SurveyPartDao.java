package com.ktdsuniversity.edu.domain.survey.part.dao;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.survey.part.vo.SurveyPartVO;

@Mapper
public interface SurveyPartDao {

	int insertNewSurveyPart(SurveyPartVO part);
	
	int deletePartBySvId(String svId);
}
