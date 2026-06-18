package com.ktdsuniversity.edu.domain.survey.result.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ktdsuniversity.edu.domain.survey.result.dao.SurveyResultDao;
import com.ktdsuniversity.edu.domain.survey.result.vo.SurveyStatVO;
import com.ktdsuniversity.edu.domain.survey.result.vo.SurveyTextAnswerVO;

@Service
public class SurveyResultServiceImpl implements SurveyResultService{

	@Autowired
	private SurveyResultDao surveyResultDao;
	
	@Override
	public List<SurveyStatVO> findSurveyStat(String svId) {
		return this.surveyResultDao.selectSurveyStat(svId);
	}
	
	@Override
	public List<SurveyTextAnswerVO> findSurveyTextAnswer(String svId) {
		return this.surveyResultDao.selectSurveyTextAnswer(svId);
	}
}
