package com.ktdsuniversity.edu.domain.survey.target.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.survey.target.vo.TargetVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.request.SearchSurveyVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.response.SurveyResponseResultRowVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.request.SurveyTargetRequestVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.response.TargetSurveyListVO;

@Mapper
public interface TargetDao {

	int selectMemberSurveyListCount(SearchSurveyVO searchSurveyVO);

	List<TargetSurveyListVO> selectMemberSurveyList(SearchSurveyVO searchSurveyVO);

	int countSurveyTarget(TargetVO targetVO);

	TargetVO selectSurveyTarget(TargetVO targetVO);

	int updateTargetYn(TargetVO updateTargetVO);

	List<SurveyResponseResultRowVO> selectSurveyResponseResult(SurveyResponseResultRowVO surveyResponseResultRowVO);
	int insertSurveyTargets(SurveyTargetRequestVO requestVO);

}
