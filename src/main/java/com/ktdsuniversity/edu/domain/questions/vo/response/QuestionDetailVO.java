package com.ktdsuniversity.edu.domain.questions.vo.response;

import java.util.List;

import com.ktdsuniversity.edu.domain.answer.vo.AnswerVO;
import com.ktdsuniversity.edu.domain.questions.vo.QuestionsVO;

public class QuestionDetailVO extends QuestionsVO{
	
	private int answerCount;
	private List<AnswerVO> answerList;
	private String admName;
	private String admEmail;
	private String usrEmail;
	
	private String nowRole;
	
	public String getAdmName() {
		return this.admName;
	}
	public void setAdmName(String admName) {
		this.admName = admName;
	}
	public String getAdmEmail() {
		return this.admEmail;
	}
	public void setAdmEmail(String admEmail) {
		this.admEmail = admEmail;
	}
	public int getAnswerCount() {
		return this.answerCount;
	}
	public void setAnswerCount(int answerCount) {
		this.answerCount = answerCount;
	}
	public List<AnswerVO> getAnswerList() {
		return this.answerList;
	}
	public void setAnswerList(List<AnswerVO> answerList) {
		this.answerList = answerList;
	}
	public String getUsrEmail() {
		return this.usrEmail;
	}
	public void setUsrEmail(String usrEmail) {
		this.usrEmail = usrEmail;
	}
	public String getNowRole() {
		return this.nowRole;
	}
	public void setNowRole(String nowRole) {
		this.nowRole = nowRole;
	}
	
	

}
