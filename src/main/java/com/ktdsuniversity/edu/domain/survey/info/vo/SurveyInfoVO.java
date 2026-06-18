package com.ktdsuniversity.edu.domain.survey.info.vo;

import com.ktdsuniversity.edu.utils.excel.annotation.ExcelColumn;

public class SurveyInfoVO {

	@ExcelColumn(headerName = "설문 번호", order = 1)
	private String svId;
	@ExcelColumn(headerName = "설문명", order = 2)
	private String svTitle;
	private String svSubTitle;
	private String svOverview;
	@ExcelColumn(headerName = "설문 문항수", order = 3)
	private int cntQstId;
	@ExcelColumn(headerName = "예상 완료시간", order = 4)
	private String svExpectedCompletionTime;
	@ExcelColumn(headerName = "진행 여부", order = 5)
	private String svStatus;
	@ExcelColumn(headerName = "전체 대상자 수", order = 6)
	private int svTrgtCount;
	@ExcelColumn(headerName = "참여자 수", order = 7)
	private int cntSbmtId;
	@ExcelColumn(headerName = "설문기간 시작", order = 8)
	private String svStartDate;
	@ExcelColumn(headerName = "설문기간 종료", order = 9)
	private String svEndDate;
	@ExcelColumn(headerName = "등록일", order = 10)
	private String svCrdtDate;
	@ExcelColumn(headerName = "등록자", order = 11)
	private String svCreatorId;
	@ExcelColumn(headerName = "수정일", order = 12)
	private String svMdfyDate;
	@ExcelColumn(headerName = "수정자", order = 13)
	private String svEditorId;
	private String envId;

	public int getCntQstId() {
		return cntQstId;
	}

	public void setCntQstId(int cntQstId) {
		this.cntQstId = cntQstId;
	}

	public String getSvOverview() {
		return svOverview;
	}

	public void setSvOverview(String svOverview) {
		this.svOverview = svOverview;
	}

	public String getSvSubTitle() {
		return svSubTitle;
	}

	public void setSvSubtitle(String svSubTitle) {
		this.svSubTitle = svSubTitle;
	}

	public int getCntSbmtId() {
		return cntSbmtId;
	}

	public void setCntSbmtId(int cntSbmtId) {
		this.cntSbmtId = cntSbmtId;
	}

	public String getSvId() {
		return svId;
	}

	public void setSvId(String svId) {
		this.svId = svId;
	}

	public String getSvTitle() {
		return svTitle;
	}

	public void setSvTitle(String svTitle) {
		this.svTitle = svTitle;
	}

	public String getSvStatus() {
		return svStatus;
	}

	public void setSvStatus(String svStatus) {
		this.svStatus = svStatus;
	}

	public String getSvStartDate() {
		return svStartDate;
	}

	public void setSvStartDate(String svStartDate) {
		this.svStartDate = svStartDate;
	}

	public String getSvEndDate() {
		return svEndDate;
	}

	public void setSvEndDate(String svEndDate) {
		this.svEndDate = svEndDate;
	}

	public String getSvCrdtDate() {
		return svCrdtDate;
	}

	public void setSvCrdtDate(String svCrdtDate) {
		this.svCrdtDate = svCrdtDate;
	}

	public String getSvMdfyDate() {
		return svMdfyDate;
	}

	public void setSvMdfyDate(String svMdfyDate) {
		this.svMdfyDate = svMdfyDate;
	}

	public int getSvTrgtCount() {
		return svTrgtCount;
	}

	public void setSvTrgtCount(int svTrgtCount) {
		this.svTrgtCount = svTrgtCount;
	}

	public String getEnvId() {
		return envId;
	}

	public void setEnvId(String envId) {
		this.envId = envId;
	}

	public String getSvCreatorId() {
		return svCreatorId;
	}

	public void setSvCreatorId(String svCreatorId) {
		this.svCreatorId = svCreatorId;
	}

	public String getSvEditorId() {
		return svEditorId;
	}

	public void setSvEditorId(String svEditorId) {
		this.svEditorId = svEditorId;
	}

	public String getSvExpectedCompletionTime() {
		return svExpectedCompletionTime;
	}

	public void setSvExpectedCompletionTime(String svExpectedCompletionTime) {
		this.svExpectedCompletionTime = svExpectedCompletionTime;
	}

}