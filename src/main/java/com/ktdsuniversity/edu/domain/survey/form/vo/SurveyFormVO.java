package com.ktdsuniversity.edu.domain.survey.form.vo;

import java.util.List;

import com.ktdsuniversity.edu.domain.survey.form.vo.response.SurveyFormPartVO;

public class SurveyFormVO {

    private String svId;
    private String title;
    private String subtitle;
    private String overview;

    private List<SurveyFormPartVO> sections;

    public String getSvId() {
        return svId;
    }

    public void setSvId(String svId) {
        this.svId = svId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public String getOverview() {
        return overview;
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public List<SurveyFormPartVO> getSections() {
        return sections;
    }

    public void setSections(List<SurveyFormPartVO> sections) {
        this.sections = sections;
    }
}
