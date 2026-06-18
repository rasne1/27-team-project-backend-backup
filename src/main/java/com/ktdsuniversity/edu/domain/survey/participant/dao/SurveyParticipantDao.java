package com.ktdsuniversity.edu.domain.survey.participant.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.survey.participant.vo.SurveyParticipantVO;

@Mapper
public interface SurveyParticipantDao {

	List<SurveyParticipantVO> selectParticipantList(String svId);

	List<String> selectTargetEmailListBySvId(String svId);

}
