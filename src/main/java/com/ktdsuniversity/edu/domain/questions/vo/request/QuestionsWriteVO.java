package com.ktdsuniversity.edu.domain.questions.vo.request;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotBlank;

public class QuestionsWriteVO {
	
	private String qnaId;

	@NotBlank(message = "제목은 반드시 입력해주세요")
	private String qnaTitle;

	@NotBlank(message = "내용을 반드시 입력해주세요")
	private String qnaContent;
	
	private String qnaName;
	private String qnaCompany;
	private String envName;

	@NotBlank(message = "질문 분야를 선택해주세요.")
	private String envId;
	
	private String usrPkId;
	private String fileGroupId;

	private List<MultipartFile> qnaFiles;
	
	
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

	public String getEnvName() {
		return this.envName;
	}

	public void setEnvName(String envName) {
		this.envName = envName;
	}

	public String getQnaId() {
		return this.qnaId;
	}

	public void setQnaId(String qnaId) {
		this.qnaId = qnaId;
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

	public List<MultipartFile> getQnaFiles() {
		return this.qnaFiles;
	}

	public void setQnaFiles(List<MultipartFile> qnaFiles) {
		this.qnaFiles = qnaFiles;
	}

	public String getFileGroupId() {
		return this.fileGroupId;
	}

	public void setFileGroupId(String fileGroupId) {
		this.fileGroupId = fileGroupId;
	}

	public String getUsrPkId() {
		return this.usrPkId;
	}

	public void setUsrPkId(String usrPkId) {
		this.usrPkId = usrPkId;
	}
	
	
}
