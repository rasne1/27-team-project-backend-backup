package com.ktdsuniversity.edu.domain.questions.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.questions.vo.request.QuestionsWriteVO;
import com.ktdsuniversity.edu.domain.questions.vo.response.QuestionContentVO;
import com.ktdsuniversity.edu.domain.questions.vo.response.QuestionDetailVO;
import com.ktdsuniversity.edu.domain.questions.vo.response.QuestionSearchVO;
import com.ktdsuniversity.edu.domain.questions.vo.response.UserQuestionInqVO;


@Mapper
public interface QuestionsDao {

	int insertNewQuestion(QuestionsWriteVO writeVO);

	QuestionDetailVO selectQuestionById(String qnaId);

	void updateCompleteQuestionState(String qnaId);
	
	void updateWaitQuestionState(String qnaId);
	
	List<QuestionSearchVO> findQuestionsList(QuestionSearchVO questionSearchVO);

	int selectQuestionsCount(QuestionSearchVO questionSearchVO);
	
	int deleteQuestionBySvId(String svId);

	List<UserQuestionInqVO> findQuestionUserInq(String usrPkId);

	int deleteOneQuestion(String qnaId);


}
