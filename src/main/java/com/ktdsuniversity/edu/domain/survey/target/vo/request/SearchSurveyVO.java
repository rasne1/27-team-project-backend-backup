package com.ktdsuniversity.edu.domain.survey.target.vo.request;

import com.ktdsuniversity.edu.domain.survey.target.vo.TargetVO;

public class SearchSurveyVO extends TargetVO {

	private String usrId; // 로그인 사용자 ID
	private String svStatus; // 진행중
	
	// 응답 상태 검색: N, I, Y, C
    private String trgtYn;

    // 설문 제목 검색
    private String keyword;

    // 기간 검색
    private String startDate;
    private String endDate;
	
	private String keyWord;

	public String getUsrId() {
		return usrId;
	}

	public void setUsrId(String usrId) {
		this.usrId = usrId;
	}

	public String getSvStatus() {
		return svStatus;
	}

	public void setSvStatus(String svStatus) {
		this.svStatus = svStatus;
	}

	public String getTrgtYn() {
		return trgtYn;
	}

	public void setTrgtYn(String trgtYn) {
		this.trgtYn = trgtYn;
	}

	public String getKeyword() {
		return keyword;
	}

	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getKeyWord() {
		return keyWord;
	}

	public void setKeyWord(String keyWord) {
		this.keyWord = keyWord;
	}



}
