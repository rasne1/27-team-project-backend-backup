package com.ktdsuniversity.edu.domain.analysis.user.vo.response;

import java.util.List;

public class UserAnalysisReportDTO {
    private List<String> skillAnalysis;
    private List<CourseRecommendItem> courseRecommendList;
    private List<TrendItem> trendList;
    private String generatedAt;

    public static class CourseRecommendItem {
        private String courseId;
        private String courseTitle;
        private String reason;

        public String getCourseId() {
            return courseId;
        }

        public void setCourseId(String courseId) {
            this.courseId = courseId;
        }

        public String getCourseTitle() {
            return courseTitle;
        }

        public void setCourseTitle(String courseTitle) {
            this.courseTitle = courseTitle;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }
    }

    public static class TrendItem {
        private String techName;
        private String reason;

        public String getTechName() {
            return techName;
        }

        public void setTechName(String techName) {
            this.techName = techName;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }
    }

    public List<String> getSkillAnalysis() {
        return skillAnalysis;
    }

    public void setSkillAnalysis(List<String> skillAnalysis) {
        this.skillAnalysis = skillAnalysis;
    }

    public List<CourseRecommendItem> getCourseRecommendList() {
        return courseRecommendList;
    }

    public void setCourseRecommendList(List<CourseRecommendItem> courseRecommendList) {
        this.courseRecommendList = courseRecommendList;
    }

    public List<TrendItem> getTrendList() {
        return trendList;
    }

    public void setTrendList(List<TrendItem> trendList) {
        this.trendList = trendList;
    }

    public String getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(String generatedAt) {
        this.generatedAt = generatedAt;
    }
}