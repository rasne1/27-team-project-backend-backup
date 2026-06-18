package com.ktdsuniversity.edu.domain.analysis.admin.vo.response;

import java.util.List;

public class AdminSkillTrendDTO {
    private List<TrendItem> trendList;
    private String generatedAt;

    public static class TrendItem {
        private String skillName;
        private int userCount;
        private double avgUseYear;
        private String avgSkillLevel;

        public String getSkillName() {
            return skillName;
        }

        public void setSkillName(String skillName) {
            this.skillName = skillName;
        }

        public int getUserCount() {
            return userCount;
        }

        public void setUserCount(int userCount) {
            this.userCount = userCount;
        }

        public double getAvgUseYear() {
            return avgUseYear;
        }

        public void setAvgUseYear(double avgUseYear) {
            this.avgUseYear = avgUseYear;
        }

        public String getAvgSkillLevel() {
            return avgSkillLevel;
        }

        public void setAvgSkillLevel(String avgSkillLevel) {
            this.avgSkillLevel = avgSkillLevel;
        }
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