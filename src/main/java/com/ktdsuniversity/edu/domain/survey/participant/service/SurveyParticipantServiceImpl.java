package com.ktdsuniversity.edu.domain.survey.participant.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ktdsuniversity.edu.domain.survey.participant.dao.SurveyParticipantDao;
import com.ktdsuniversity.edu.domain.survey.participant.vo.SurveyParticipantVO;
import com.ktdsuniversity.edu.domain.survey.participant.vo.response.SearchResultVO;

@Service
public class SurveyParticipantServiceImpl implements SurveyParticipantService{

	@Autowired
	private SurveyParticipantDao surveyParticipantDao;
	
	@Override
	public SearchResultVO findAllParticipant(String svId) {
		List<SurveyParticipantVO> list = this.surveyParticipantDao.selectParticipantList(svId);
		
		SearchResultVO result = new SearchResultVO();
		result.setResult(list);
		return result;
	}
}
