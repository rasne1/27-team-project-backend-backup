package com.ktdsuniversity.edu.domain.survey.info.vo.response;

import java.util.List;

import com.ktdsuniversity.edu.domain.survey.info.vo.SurveyInfoVO;


public class SearchResultVO {

	private List<SurveyInfoVO> result;
	private int count;

	public List<SurveyInfoVO> getResult() {
		return this.result;
	}

	public void setResult(List<SurveyInfoVO> result) {
		this.result = result;
	}

	public int getCount() {
		return this.count;
	}

	public void setCount(int count) {
		this.count = count;
	}
}
