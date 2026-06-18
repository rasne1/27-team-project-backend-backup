package com.ktdsuniversity.edu.domain.survey.detail.service;

import java.util.List;
import com.ktdsuniversity.edu.domain.survey.detail.vo.SurveyDetailVO;

public interface SurveyDetailService {
    List<SurveyDetailVO> findSurveyDetail(String svId);

    List<SurveyDetailVO> getSurveyDetailUpdate(String svId);
}