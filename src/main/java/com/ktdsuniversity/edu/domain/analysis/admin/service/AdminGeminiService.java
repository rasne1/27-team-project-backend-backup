package com.ktdsuniversity.edu.domain.analysis.admin.service;

import com.ktdsuniversity.edu.domain.analysis.admin.vo.response.AdminAnalysisReportDTO;
import com.ktdsuniversity.edu.domain.analysis.admin.vo.response.AdminSkillTrendDTO;

public interface AdminGeminiService {
    void generateAndSave();

    AdminAnalysisReportDTO getReport();

    AdminSkillTrendDTO getTrend();
}
