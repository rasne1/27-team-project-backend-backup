package com.ktdsuniversity.edu.domain.survey.form.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.survey.form.vo.SurveyFormVO;
import com.ktdsuniversity.edu.domain.survey.form.vo.response.SurveyFormOptionVO;
import com.ktdsuniversity.edu.domain.survey.form.vo.response.SurveyFormPartVO;
import com.ktdsuniversity.edu.domain.survey.form.vo.response.SurveyFormQuestionVO;

@Mapper
public interface SurveyFormDao {

	SurveyFormVO selectSurveyInfo(String svId);

	List<SurveyFormPartVO> selectSurveyParts(String svId);

	List<SurveyFormQuestionVO> selectQuestionsByPartId(String sectionId);

	List<SurveyFormOptionVO> selectOptionsByQuestionId(String questionId);

}
