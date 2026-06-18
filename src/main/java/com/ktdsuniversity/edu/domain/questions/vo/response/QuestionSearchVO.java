package com.ktdsuniversity.edu.domain.questions.vo.response;

import java.time.LocalDate;

import com.ktdsuniversity.edu.domain.questions.vo.QuestionsVO;

public class QuestionSearchVO extends QuestionsVO{

	private String calculatedDate; // 날짜계산
	private String qnaManagerName;
	private String qnaCreateDateStr;
	private String qnaUpdateDateStr;
	

	
	
	

	public String getQnaCreateDateStr() {
		return this.qnaCreateDateStr;
	}

	public void setQnaCreateDateStr(String qnaCreateDateStr) {
		this.qnaCreateDateStr = qnaCreateDateStr;
	}

	public String getQnaUpdateDateStr() {
		return this.qnaUpdateDateStr;
	}

	public void setQnaUpdateDateStr(String qnaUpdateDateStr) {
		this.qnaUpdateDateStr = qnaUpdateDateStr;
	}

	public String getQnaManagerName() {
		return this.qnaManagerName;
	}

	public void setQnaManagerName(String qnaManagerName) {
		this.qnaManagerName = qnaManagerName;
	}

	public String getCalculatedDate() {
		return this.calculatedDate;
	}

	public void setCalculatedDate(String calculatedDate) {
		this.calculatedDate = calculatedDate;
	}

}
