package com.ktdsuniversity.edu.domain.user.vo.request;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public class AdminRegistVO {

	private String arPkId;
	private String arReqDate;
	private String admPkId;
	private String admId;
	private String admEmail;
	private String admName;
	private String admPassword;
	private String admCompanyName;
	private String admCreateId;
	private String fileGroupId;

	private List<MultipartFile> fileList;

	public String getArPkId() {
		return arPkId;
	}

	public void setArPkId(String arPkId) {
		this.arPkId = arPkId;
	}

	public String getArReqDate() {
		return arReqDate;
	}

	public void setArReqDate(String arReqDate) {
		this.arReqDate = arReqDate;
	}

	public String getAdmPkId() {
		return admPkId;
	}

	public void setAdmPkId(String admPkId) {
		this.admPkId = admPkId;
	}

	public String getAdmId() {
		return admId;
	}

	public void setAdmId(String admId) {
		this.admId = admId;
	}

	public String getAdmEmail() {
		return admEmail;
	}

	public void setAdmEmail(String admEmail) {
		this.admEmail = admEmail;
	}

	public String getAdmName() {
		return admName;
	}

	public void setAdmName(String admName) {
		this.admName = admName;
	}

	public String getAdmPassword() {
		return admPassword;
	}

	public void setAdmPassword(String admPassword) {
		this.admPassword = admPassword;
	}

	public String getAdmCompanyName() {
		return admCompanyName;
	}

	public void setAdmCompanyName(String admCompanyName) {
		this.admCompanyName = admCompanyName;
	}

	public String getAdmCreateId() {
		return admCreateId;
	}

	public void setAdmCreateId(String admCreateId) {
		this.admCreateId = admCreateId;
	}

	public String getFileGroupId() {
		return fileGroupId;
	}

	public void setFileGroupId(String fileGroupId) {
		this.fileGroupId = fileGroupId;
	}

	public List<MultipartFile> getFileList() {
		return fileList;
	}

	public void setFileList(List<MultipartFile> fileList) {
		this.fileList = fileList;
	}

}
