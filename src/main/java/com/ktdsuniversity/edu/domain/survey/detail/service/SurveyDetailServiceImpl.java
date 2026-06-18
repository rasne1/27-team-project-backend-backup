package com.ktdsuniversity.edu.domain.survey.detail.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ktdsuniversity.edu.domain.survey.detail.dao.SurveyDetailDao;
import com.ktdsuniversity.edu.domain.survey.detail.vo.SurveyDetailVO;

@Service
public class SurveyDetailServiceImpl implements SurveyDetailService {

    @Autowired
    private SurveyDetailDao surveyDetailDao;

    @Override
    public List<SurveyDetailVO> findSurveyDetail(String svId) {
        return this.surveyDetailDao.selectSurveyDetail(svId);
    }
    
    @Override
    public List<SurveyDetailVO> getSurveyDetailUpdate(String svId) {
        return this.surveyDetailDao.selectSurveyDetailUpdate(svId);
    }
}