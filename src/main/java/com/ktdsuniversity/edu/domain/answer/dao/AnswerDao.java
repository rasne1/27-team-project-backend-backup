package com.ktdsuniversity.edu.domain.answer.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.domain.answer.vo.AnswerVO;
import com.ktdsuniversity.edu.domain.answer.vo.request.AnswerWriteVO;

import jakarta.validation.Valid;

@Mapper
public interface AnswerDao {

	int insertNewAnswer(AnswerWriteVO answerWriteVO);

	AnswerVO selectAnswerbyAnsId(String ansId);

	List<AnswerVO> selectAnswerByQnaIdList(String qnaId);

	int selectAnswerCount(String qnaId);

}
