package com.ktdsuniversity.edu.common.account.vo.response;

import com.ktdsuniversity.edu.domain.admin.vo.response.AdminLoginInfoVO;
import com.ktdsuniversity.edu.domain.user.vo.response.UserLoginInfoVO;

public class LoginInfoVO {

	private String name;
	private String companyName;
	private String filePath;
	private String fileExtension;

	public static LoginInfoVO fromUser(UserLoginInfoVO user) {
		LoginInfoVO loginInfo = new LoginInfoVO();
		loginInfo.name = user.getUsrName();
		loginInfo.companyName = user.getUsrCompanyName();
		loginInfo.filePath = user.getFilePath();
		loginInfo.fileExtension = user.getFileExtension();
		return loginInfo;
	}

	public static LoginInfoVO fromAdmin(AdminLoginInfoVO admin) {
		LoginInfoVO loginInfo = new LoginInfoVO();
		loginInfo.name = admin.getAdmName();
		loginInfo.companyName = "관리자 본부";
		loginInfo.filePath = admin.getFilePath();
		loginInfo.fileExtension = admin.getFileExtension();
		return loginInfo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getFileExtension() {
		return fileExtension;
	}

	public void setFileExtension(String fileExtension) {
		this.fileExtension = fileExtension;
	}

}
