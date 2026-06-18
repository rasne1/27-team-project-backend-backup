package com.ktdsuniversity.edu.domain.questions.service;

import java.util.List;

import com.ktdsuniversity.edu.domain.questions.vo.QuestionsVO;
import com.ktdsuniversity.edu.domain.questions.vo.request.QuestionsWriteVO;
import com.ktdsuniversity.edu.domain.questions.vo.response.QuestionDetailVO;
import com.ktdsuniversity.edu.domain.questions.vo.response.QuestionSearchVO;
import com.ktdsuniversity.edu.domain.questions.vo.response.UserQuestionInqVO;

public interface QuestionsService {

	boolean createNewQuestion(QuestionsWriteVO writeVO);

	QuestionDetailVO selectOneByquestionId(String qnaId, String role);
	
	List<QuestionSearchVO> findQuestionsList(QuestionSearchVO questionSearchVO);

	int selectQuestionsCount(QuestionSearchVO questionSearchVO);

	List<UserQuestionInqVO> findQuestionUserInqList(String targetId);

	boolean deleteQuestionOrAnswer(String qnaId);

}
