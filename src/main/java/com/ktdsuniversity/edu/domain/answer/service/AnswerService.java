package com.ktdsuniversity.edu.domain.answer.service;

import com.ktdsuniversity.edu.domain.answer.vo.AnswerVO;
import com.ktdsuniversity.edu.domain.answer.vo.request.AnswerWriteVO;

import jakarta.validation.Valid;

public interface AnswerService {

	AnswerVO createNewAnswer(AnswerWriteVO answerWriteVO,
			String targetId, String targetRole);

}
