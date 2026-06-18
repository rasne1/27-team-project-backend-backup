package com.ktdsuniversity.edu.domain.course.vo;

public class CourseRecommendationVO {
    private String courseRecommendId;
    private String usrId;
    private String courseId;
    private int courseCostEfficiency;
    private int courseRecommendScore;
    private String courseRecommendReason;
    private String cacheDate;

    public String getCourseRecommendId() {
        return courseRecommendId;
    }

    public void setCourseRecommendId(String courseRecommendId) {
        this.courseRecommendId = courseRecommendId;
    }

    public String getUsrId() {
        return usrId;
    }

    public void setUsrId(String usrId) {
        this.usrId = usrId;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public int getCourseCostEfficiency() {
        return courseCostEfficiency;
    }

    public void setCourseCostEfficiency(int courseCostEfficiency) {
        this.courseCostEfficiency = courseCostEfficiency;
    }

    public int getCourseRecommendScore() {
        return courseRecommendScore;
    }

    public void setCourseRecommendScore(int courseRecommendScore) {
        this.courseRecommendScore = courseRecommendScore;
    }

    public String getCourseRecommendReason() {
        return courseRecommendReason;
    }

    public void setCourseRecommendReason(String courseRecommendReason) {
        this.courseRecommendReason = courseRecommendReason;
    }

    public String getCacheDate() {
        return cacheDate;
    }

    public void setCacheDate(String cacheDate) {
        this.cacheDate = cacheDate;
    }
}
