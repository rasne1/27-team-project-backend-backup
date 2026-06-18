package com.ktdsuniversity.edu.domain.survey.target.vo.response;

import java.util.List;

public class TargetSurveySearchResultVO {

    private List<TargetSurveyListVO> result;
    private int count;

    public List<TargetSurveyListVO> getResult() {
        return result;
    }

    public void setResult(List<TargetSurveyListVO> result) {
        this.result = result;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
