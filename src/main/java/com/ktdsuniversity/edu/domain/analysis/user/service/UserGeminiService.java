package com.ktdsuniversity.edu.domain.analysis.user.service;

import com.ktdsuniversity.edu.domain.analysis.user.vo.response.UserAnalysisReportDTO;

public interface UserGeminiService {
    UserAnalysisReportDTO getReport(String usrPkId);

    void generateAndSave(String usrPkId);
}
