package com.ktdsuniversity.edu.domain.answer.vo;

import java.util.List;

import com.ktdsuniversity.edu.domain.file.vo.FileVO;

public class AnswerVO {
	
	private String ansId;
	
	private String ansContent;
	private String ansName;
	
	private String usrPkId;
	private String admPkId;
	private String qnaId;
	private String topAnsId;
	private String ansCreateDate;
	
	private String fileGroupId;
	private List<FileVO> fileList;
	
	private String writeRole;
	private String ansState;
	
	public String getAnsId() {
		return this.ansId;
	}
	public void setAnsId(String ansId) {
		this.ansId = ansId;
	}
	public String getAnsContent() {
		return this.ansContent;
	}
	public void setAnsContent(String ansContent) {
		this.ansContent = ansContent;
	}
	public String getAnsName() {
		return this.ansName;
	}
	public void setAnsName(String ansName) {
		this.ansName = ansName;
	}
	public String getFileGroupId() {
		return this.fileGroupId;
	}
	public void setFileGroupId(String fileGroupId) {
		this.fileGroupId = fileGroupId;
	}
	public String getQnaId() {
		return this.qnaId;
	}
	public void setQnaId(String qnaId) {
		this.qnaId = qnaId;
	}
	public String getTopAnsId() {
		return this.topAnsId;
	}
	public void setTopAnsId(String topAnsId) {
		this.topAnsId = topAnsId;
	}
	public String getUsrPkId() {
		return this.usrPkId;
	}
	public void setUsrPkId(String usrPkId) {
		this.usrPkId = usrPkId;
	}
	public String getAdmPkId() {
		return this.admPkId;
	}
	public void setAdmPkId(String admPkId) {
		this.admPkId = admPkId;
	}
	public String getWriteRole() {
		return this.writeRole;
	}
	public void setWriteRole(String writeRole) {
		this.writeRole = writeRole;
	}
	public String getAnsState() {
		return this.ansState;
	}
	public void setAnsState(String ansState) {
		this.ansState = ansState;
	}
	public String getAnsCreateDate() {
		return this.ansCreateDate;
	}
	public void setAnsCreateDate(String ansCreateDate) {
		this.ansCreateDate = ansCreateDate;
	}
	public List<FileVO> getFileList() {
		return this.fileList;
	}
	public void setFileList(List<FileVO> fileList) {
		this.fileList = fileList;
	}
	
}
