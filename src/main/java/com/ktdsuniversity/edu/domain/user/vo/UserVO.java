package com.ktdsuniversity.edu.domain.user.vo;

import java.time.LocalDateTime;
import java.util.List;

import com.ktdsuniversity.edu.domain.environment.vo.EnvironmentVO;
import com.ktdsuniversity.edu.domain.survey.info.vo.SurveyInfoVO;
import com.ktdsuniversity.edu.utils.excel.annotation.ExcelAssociation;
import com.ktdsuniversity.edu.utils.excel.annotation.ExcelColumn;

public class UserVO {
	private String usrPkId;
	@ExcelColumn(headerName = "아이디", order = 1)
	private String usrId;
	@ExcelColumn(headerName = "이메일", order = 2)
	private String usrEmail;
	@ExcelColumn(headerName = "이름", order = 3)
	private String usrName;
	private String usrPassword;
	@ExcelColumn(headerName = "회사명", order = 4)
	private String usrCompanyName;
	@ExcelColumn(headerName = "가입일", order = 5)
	private String usrRegistDate;
	@ExcelColumn(headerName = "수정일", order = 6)
	private String usrModifyDate;
	private String usrModifyId;
	private String usrModifyName;
	private String usrLatestPasswordChangeDate;
	@ExcelColumn(headerName = "로그인 시간", order = 7)
	private String usrLoginDate;
	@ExcelColumn(headerName = "로그인 IP", order = 8)
	private String usrLatestLoginIp;
	private int usrLoginFailCount;
	private String usrLatestLoginFailDate;
	private String usrBlockYn;
	private String usrIsPasswordReset;
	private String fileGroupId;
	@ExcelAssociation
	private EnvironmentVO usrStatus;
	private String usrDelDate;
	private String usrDelReason;
	private List<String> roles;
	private List<PasswordChangeHistoryVO> passwordChangeHistory;
	private String accountType;
	private List<SurveyInfoVO> surveyHistory;
	private LocalDateTime usrLoginExpireDate;

	public LocalDateTime getUsrLoginExpireDate() {
		return this.usrLoginExpireDate;
	}

	public void setUsrLoginExpireDate(LocalDateTime usrLoginExpireDate) {
		this.usrLoginExpireDate = usrLoginExpireDate;
	}

	public String getUsrIsPasswordReset() {
		return this.usrIsPasswordReset;
	}

	public void setUsrIsPasswordReset(String usrIsPasswordReset) {
		this.usrIsPasswordReset = usrIsPasswordReset;
	}

	public List<SurveyInfoVO> getSurveyHistory() {
		return this.surveyHistory;
	}

	public void setSurveyHistory(List<SurveyInfoVO> surveyHistory) {
		this.surveyHistory = surveyHistory;
	}

	public String getUsrModifyName() {
		return this.usrModifyName;
	}

	public void setUsrModifyName(String usrModifyName) {
		this.usrModifyName = usrModifyName;
	}

	public String getAccountType() {
		return this.accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getUsrModifyId() {
		return this.usrModifyId;
	}

	public void setUsrModifyId(String usrModifyId) {
		this.usrModifyId = usrModifyId;
	}

	public List<PasswordChangeHistoryVO> getPasswordChangeHistory() {
		return this.passwordChangeHistory;
	}

	public void setPasswordChangeHistory(List<PasswordChangeHistoryVO> passwordChangeHistory) {
		this.passwordChangeHistory = passwordChangeHistory;
	}

	public String getUsrPkId() {
		return this.usrPkId;
	}

	public void setUsrPkId(String usrPkId) {
		this.usrPkId = usrPkId;
	}

	public String getUsrDelDate() {
		return this.usrDelDate;
	}

	public void setUsrDelDate(String usrDelDate) {
		this.usrDelDate = usrDelDate;
	}

	public String getUsrDelReason() {
		return this.usrDelReason;
	}

	public void setUsrDelReason(String usrDelReason) {
		this.usrDelReason = usrDelReason;
	}

	public String getUsrId() {
		return usrId;
	}

	public void setUsrId(String usrId) {
		this.usrId = usrId;
	}

	public String getUsrEmail() {
		return usrEmail;
	}

	public void setUsrEmail(String usrEmail) {
		this.usrEmail = usrEmail;
	}

	public String getUsrName() {
		return usrName;
	}

	public void setUsrName(String usrName) {
		this.usrName = usrName;
	}

	public String getUsrPassword() {
		return usrPassword;
	}

	public void setUsrPassword(String usrPassword) {
		this.usrPassword = usrPassword;
	}

	public String getUsrCompanyName() {
		return usrCompanyName;
	}

	public void setUsrCompanyName(String usrCompanyName) {
		this.usrCompanyName = usrCompanyName;
	}

	public String getUsrRegistDate() {
		return usrRegistDate;
	}

	public void setUsrRegistDate(String usrRegistDate) {
		this.usrRegistDate = usrRegistDate;
	}

	public String getUsrModifyDate() {
		return usrModifyDate;
	}

	public void setUsrModifyDate(String usrModifyDate) {
		this.usrModifyDate = usrModifyDate;
	}

	public String getUsrLatestPasswordChangeDate() {
		return usrLatestPasswordChangeDate;
	}

	public void setUsrLatestPasswordChangeDate(String usrLatestPasswordChangeDate) {
		this.usrLatestPasswordChangeDate = usrLatestPasswordChangeDate;
	}

	public String getUsrLoginDate() {
		return usrLoginDate;
	}

	public void setUsrLoginDate(String usrLoginDate) {
		this.usrLoginDate = usrLoginDate;
	}

	public String getUsrLatestLoginIp() {
		return usrLatestLoginIp;
	}

	public void setUsrLatestLoginIp(String usrLatestLoginIp) {
		this.usrLatestLoginIp = usrLatestLoginIp;
	}

	public int getUsrLoginFailCount() {
		return usrLoginFailCount;
	}

	public void setUsrLoginFailCount(int usrLoginFailCount) {
		this.usrLoginFailCount = usrLoginFailCount;
	}

	public String getUsrLatestLoginFailDate() {
		return usrLatestLoginFailDate;
	}

	public void setUsrLatestLoginFailDate(String usrLatestLoginFailDate) {
		this.usrLatestLoginFailDate = usrLatestLoginFailDate;
	}

	public String getUsrBlockYn() {
		return usrBlockYn;
	}

	public void setUsrBlockYn(String usrBlockYn) {
		this.usrBlockYn = usrBlockYn;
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

	public List<String> getRoles() {
		return this.roles;
	}

	public void setRoles(List<String> roles) {
		this.roles = roles;
	}

}
