package com.ktdsuniversity.edu.domain.analysis.admin.vo.response;

import java.util.List;

public class AdminAnalysisReportDTO {

    private List<String> weaknessComment;
    private List<PackageItem> packageList;
    private String generatedAt;

    public static class PackageItem {
        private String packageName;
        private String reason;

        public String getPackageName() {
            return packageName;
        }

        public void setPackageName(String packageName) {
            this.packageName = packageName;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }
    }

    public List<String> getWeaknessComment() {
        return weaknessComment;
    }

    public void setWeaknessComment(List<String> weaknessComment) {
        this.weaknessComment = weaknessComment;
    }

    public List<PackageItem> getPackageList() {
        return packageList;
    }

    public void setPackageList(List<PackageItem> packageList) {
        this.packageList = packageList;
    }

    public String getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(String generatedAt) {
        this.generatedAt = generatedAt;
    }
}
