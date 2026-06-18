package com.ktdsuniversity.edu.domain.questions.vo;

import java.time.LocalDate;
import java.util.List;

import com.ktdsuniversity.edu.common.pagination.vo.PaginationVO;
import com.ktdsuniversity.edu.domain.file.vo.FileVO;

public class QuestionsVO extends PaginationVO{

	private String qnaId;
	private String qnaState;
	private LocalDate qnaCreateDate;
	private LocalDate qnaUpdateDate;
	private String qnaTitle;
	private String qnaContent;

	private String qnaName;
	private String qnaCompany;	
	private String qnaEnvName;
	
	//외래키 
	private String usrPkId;
	private String envId;
	private String fileGroupId;

	private List<FileVO> fileList;
	
	public String getQnaName() {
		return this.qnaName;
	}

	public void setQnaName(String qnaName) {
		this.qnaName = qnaName;
	}

	public String getQnaCompany() {
		return this.qnaCompany;
	}

	public void setQnaCompany(String qnaCompany) {
		this.qnaCompany = qnaCompany;
	}

	
	public String getQnaEnvName() {
		return qnaEnvName;
	}

	public void setQnaEnvName(String qnaEnvName) {
		this.qnaEnvName = qnaEnvName;
	}

	public String getQnaId() {
		return this.qnaId;
	}

	public void setQnaId(String qnaId) {
		this.qnaId = qnaId;
	}

	public String getQnaState() {
		return this.qnaState;
	}

	public void setQnaState(String qnaState) {
		this.qnaState = qnaState;
	}

	public LocalDate getQnaCreateDate() {
		return this.qnaCreateDate;
	}

	public void setQnaCreateDate(LocalDate qnaCreateDate) {
		this.qnaCreateDate = qnaCreateDate;
	}

	public LocalDate getQnaUpdateDate() {
		return this.qnaUpdateDate;
	}

	public void setQnaUpdateDate(LocalDate qnaUpdateDate) {
		this.qnaUpdateDate = qnaUpdateDate;
	}

	public String getQnaTitle() {
		return this.qnaTitle;
	}

	public void setQnaTitle(String qnaTitle) {
		this.qnaTitle = qnaTitle;
	}

	public String getQnaContent() {
		return this.qnaContent;
	}

	public void setQnaContent(String qnaContent) {
		this.qnaContent = qnaContent;
	}
	public String getEnvId() {
		return this.envId;
	}

	public void setEnvId(String envId) {
		this.envId = envId;
	}

	public String getFileGroupId() {
		return this.fileGroupId;
	}

	public void setFileGroupId(String fileGroupId) {
		this.fileGroupId = fileGroupId;
	}
	
	public List<FileVO> getFileList() {
		return this.fileList;
	}

	public void setFileList(List<FileVO> fileList) {
		this.fileList = fileList;
	}

	public String getUsrPkId() {
		return this.usrPkId;
	}

	public void setUsrPkId(String usrPkId) {
		this.usrPkId = usrPkId;
	}
	
	
}
