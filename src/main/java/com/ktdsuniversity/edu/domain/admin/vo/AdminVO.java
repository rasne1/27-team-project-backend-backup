package com.ktdsuniversity.edu.domain.admin.vo;

import java.util.List;

import com.ktdsuniversity.edu.domain.environment.vo.EnvironmentVO;

public class AdminVO {

	private String admPkId;
	private String admId;
	private String admEmail;
	private String admName;
	private String admPassword;
	private String admCreateId;
	private String admRegistDate;
	private String admLatestPasswordChangeDate;
	private String admLoginDate;
	private String admLatestLoginIp;
	private int admLoginFailCount;
	private String admLatestLoginFailDate;
	private String fileGroupId;
	private EnvironmentVO usrStatus; // 관리자 상태
	private String admModifyDate;
	private String admModifyId;
	private String admDelDate;
	private String admDelReason;
	private List<String> roles;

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

	public String getAdmCreateId() {
		return admCreateId;
	}

	public void setAdmCreateId(String admCreateId) {
		this.admCreateId = admCreateId;
	}

	public String getAdmRegistDate() {
		return admRegistDate;
	}

	public void setAdmRegistDate(String admRegistDate) {
		this.admRegistDate = admRegistDate;
	}

	public String getAdmLatestPasswordChangeDate() {
		return admLatestPasswordChangeDate;
	}

	public void setAdmLatestPasswordChangeDate(String admLatestPasswordChangeDate) {
		this.admLatestPasswordChangeDate = admLatestPasswordChangeDate;
	}

	public String getAdmLoginDate() {
		return admLoginDate;
	}

	public void setAdmLoginDate(String admLoginDate) {
		this.admLoginDate = admLoginDate;
	}

	public String getAdmLatestLoginIp() {
		return admLatestLoginIp;
	}

	public void setAdmLatestLoginIp(String admLatestLoginIp) {
		this.admLatestLoginIp = admLatestLoginIp;
	}

	public int getAdmLoginFailCount() {
		return admLoginFailCount;
	}

	public void setAdmLoginFailCount(int admLoginFailCount) {
		this.admLoginFailCount = admLoginFailCount;
	}

	public String getAdmLatestLoginFailDate() {
		return admLatestLoginFailDate;
	}

	public void setAdmLatestLoginFailDate(String admLatestLoginFailDate) {
		this.admLatestLoginFailDate = admLatestLoginFailDate;
	}

	public String getFileGroupId() {
		return fileGroupId;
	}

	public void setFileGroupId(String fileGroupId) {
		this.fileGroupId = fileGroupId;
	}

	public EnvironmentVO getUsrStatus() {
		return usrStatus;
	}

	public void setUsrStatus(EnvironmentVO usrStatus) {
		this.usrStatus = usrStatus;
	}

	public String getAdmModifyDate() {
		return admModifyDate;
	}

	public void setAdmModifyDate(String admModifyDate) {
		this.admModifyDate = admModifyDate;
	}

	public String getAdmModifyId() {
		return admModifyId;
	}

	public void setAdmModifyId(String admModifyId) {
		this.admModifyId = admModifyId;
	}

	public String getAdmDelDate() {
		return admDelDate;
	}

	public void setAdmDelDate(String admDelDate) {
		this.admDelDate = admDelDate;
	}

	public String getAdmDelReason() {
		return admDelReason;
	}

	public void setAdmDelReason(String admDelReason) {
		this.admDelReason = admDelReason;
	}

	public List<String> getRoles() {
		return roles;
	}

	public void setRoles(List<String> roles) {
		this.roles = roles;
	}

}
