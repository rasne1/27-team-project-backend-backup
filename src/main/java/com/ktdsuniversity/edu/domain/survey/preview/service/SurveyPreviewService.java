package com.ktdsuniversity.edu.domain.survey.preview.service;

import java.util.List;

import com.ktdsuniversity.edu.domain.survey.preview.vo.SurveyPreviewVO;

public interface SurveyPreviewService {

    List<SurveyPreviewVO> findSurveyPreviewStat(String svId);

    List<SurveyPreviewVO> findSurveyPreviewTextAnswer(String svId);

    SurveyPreviewVO findSurveyParticipation(String svId);
    
    List<SurveyPreviewVO> findSurveyCompareStat(String svId);
    
    List<SurveyPreviewVO> findSurveyCompareTextAnswer(String svId);
}