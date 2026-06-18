package com.ktdsuniversity.edu.domain.answer.vo.request;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotBlank;

public class AnswerWriteVO {
	
	private String ansId;

	@NotBlank(message = "답변 내용은 필수 입력 항목입니다.")
	private String ansContent;
	private String ansName;
	
	private String usrPkId;
	private String usrEmail;
	private String admPkId;

	@NotBlank(message = "질문 ID는 필수 항목입니다.")
	private String qnaId;
	private String topAnsId;

	private String fileGroupId;
	private List<MultipartFile> ansFiles;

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

	public String getFileGroupId() {
		return this.fileGroupId;
	}

	public void setFileGroupId(String fileGroupId) {
		this.fileGroupId = fileGroupId;
	}

	public List<MultipartFile> getAnsFiles() {
		return this.ansFiles;
	}

	public void setAnsFiles(List<MultipartFile> ansFiles) {
		this.ansFiles = ansFiles;
	}

	public String getAnsId() {
		return this.ansId;
	}

	public void setAnsId(String ansId) {
		this.ansId = ansId;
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

	public String getUsrEmail() {
		return this.usrEmail;
	}

	public void setUsrEmail(String usrEmail) {
		this.usrEmail = usrEmail;
	}
	
	
	
}
