package com.ktdsuniversity.edu.domain.analysis.admin.web;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.analysis.admin.service.AdminGeminiService;
import com.ktdsuniversity.edu.domain.analysis.admin.vo.response.AdminAnalysisReportDTO;
import com.ktdsuniversity.edu.domain.analysis.admin.vo.response.AdminSkillTrendDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/dashboard")
public class AdminDashboardApiController {

    @Autowired
    private AdminGeminiService adminGeminiService;

    @GetMapping("/ai-report")
    public ResponseEntity<ResponseDTO> getAiReport() {
        AdminAnalysisReportDTO result = adminGeminiService.getReport();
        return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ResponseDTO> refresh() {
        adminGeminiService.generateAndSave();
        return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), "AI 분석이 완료되었습니다."));
    }

    @GetMapping("/skill-trend")
    public ResponseEntity<ResponseDTO> getSkillTrend() {
        AdminSkillTrendDTO result = adminGeminiService.getTrend();
        return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
    }
}