package com.ktdsuniversity.edu.domain.survey.preview.vo;

public class SurveyPreviewVO {

    private String ptTitle;
    private String qstContent;
    private String optContent;
    private String envId;
    private int answCount;
    private String answText;
    private int totalTarget;
    private int completedCount;
    private double participationRate;
    private String ptId;
    private double avgScore;

    public String getPtTitle() {
        return ptTitle;
    }

    public void setPtTitle(String ptTitle) {
        this.ptTitle = ptTitle;
    }

    public String getQstContent() {
        return qstContent;
    }

    public String getPtId() {
		return ptId;
	}

	public void setPtId(String ptId) {
		this.ptId = ptId;
	}

	public void setQstContent(String qstContent) {
        this.qstContent = qstContent;
    }

    public String getOptContent() {
        return optContent;
    }

    public void setOptContent(String optContent) {
        this.optContent = optContent;
    }

    public String getEnvId() {
        return envId;
    }

    public void setEnvId(String envId) {
        this.envId = envId;
    }

    public int getAnswCount() {
        return answCount;
    }

    public void setAnswCount(int answCount) {
        this.answCount = answCount;
    }

    public String getAnswText() {
        return answText;
    }

    public void setAnswText(String answText) {
        this.answText = answText;
    }

    public int getTotalTarget() {
        return totalTarget;
    }

    public void setTotalTarget(int totalTarget) {
        this.totalTarget = totalTarget;
    }

    public int getCompletedCount() {
        return completedCount;
    }

    public void setCompletedCount(int completedCount) {
        this.completedCount = completedCount;
    }

    public double getParticipationRate() {
        return participationRate;
    }

    public void setParticipationRate(double participationRate) {
        this.participationRate = participationRate;
    }

	public double getAvgScore() {
		return this.avgScore;
	}

	public void setAvgScore(double avgScore) {
		this.avgScore = avgScore;
	}
    
    
}