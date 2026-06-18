package com.ktdsuniversity.edu.domain.survey.target.service;

import com.ktdsuniversity.edu.domain.survey.target.vo.TargetVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.request.SearchSurveyVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.response.SurveyResponseResultVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.request.SurveyTargetRequestVO;
import com.ktdsuniversity.edu.domain.survey.target.vo.response.TargetSurveySearchResultVO;

public interface TargetService {

	TargetSurveySearchResultVO findMemberSurveyList(SearchSurveyVO searchSurveyVO);

	boolean cancelSurveyTarget(TargetVO targetVO);

	SurveyResponseResultVO findSurveyResponseResult(String svId, String usrId);
	boolean registerTargets(SurveyTargetRequestVO requestVO);

}
