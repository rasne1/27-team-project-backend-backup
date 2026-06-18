package com.ktdsuniversity.edu.domain.analysis.user.web;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.analysis.user.service.UserGeminiService;
import com.ktdsuniversity.edu.domain.analysis.user.vo.response.UserAnalysisReportDTO;
import com.ktdsuniversity.edu.utils.AuthUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user/dashboard")
public class UserDashboardApiController {

    @Autowired
    private UserGeminiService userGeminiService;

    @GetMapping("/ai-report")
    public ResponseEntity<ResponseDTO> getAiReport() {
        String usrPkId = AuthUtil.getPkId();
        UserAnalysisReportDTO result = this.userGeminiService.getReport(usrPkId);
        return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), result));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ResponseDTO> refresh() {
        String usrPkId = AuthUtil.getPkId();
        this.userGeminiService.generateAndSave(usrPkId);
        return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), "AI 분석이 완료되었습니다."));
    }
}
