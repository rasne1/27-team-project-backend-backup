package com.ktdsuniversity.edu.domain.survey.preview.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.survey.preview.vo.SurveyPreviewVO;

@Mapper
public interface SurveyPreviewDao {

    List<SurveyPreviewVO> selectSurveyPreviewStat(String svId);

    List<SurveyPreviewVO> selectSurveyPreviewTextAnswer(String svId);

    SurveyPreviewVO selectSurveyParticipation(String svId);

    List<SurveyPreviewVO> selectSurveyCompareStat(String svId);

    List<SurveyPreviewVO> selectSurveyCompareTextAnswer(String svId);
}