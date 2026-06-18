package com.ktdsuniversity.edu.domain.survey.preview.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ktdsuniversity.edu.domain.survey.preview.dao.SurveyPreviewDao;
import com.ktdsuniversity.edu.domain.survey.preview.vo.SurveyPreviewVO;

@Service
public class SurveyPreviewServiceImpl implements SurveyPreviewService {

    @Autowired
    private SurveyPreviewDao surveyPreviewDao;

    @Override
    public List<SurveyPreviewVO> findSurveyPreviewStat(String svId) {
        return this.surveyPreviewDao.selectSurveyPreviewStat(svId);
    }

    @Override
    public List<SurveyPreviewVO> findSurveyPreviewTextAnswer(String svId) {
        return this.surveyPreviewDao.selectSurveyPreviewTextAnswer(svId);
    }

    @Override
    public SurveyPreviewVO findSurveyParticipation(String svId) {
        return this.surveyPreviewDao.selectSurveyParticipation(svId);
    }
    
    @Override
    public List<SurveyPreviewVO> findSurveyCompareStat(String svId) {
        return this.surveyPreviewDao.selectSurveyCompareStat(svId);
    }
    
    @Override
    public List<SurveyPreviewVO> findSurveyCompareTextAnswer(String svId) {
        return this.surveyPreviewDao.selectSurveyCompareTextAnswer(svId);
    }
}