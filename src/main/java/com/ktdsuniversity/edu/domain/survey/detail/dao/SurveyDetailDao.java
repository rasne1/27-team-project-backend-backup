package com.ktdsuniversity.edu.domain.survey.detail.dao;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ktdsuniversity.edu.domain.survey.detail.vo.SurveyDetailVO;

@Mapper
public interface SurveyDetailDao {
    List<SurveyDetailVO> selectSurveyDetail(String svId);
    
    List<SurveyDetailVO> selectSurveyDetailUpdate(String svId);
}