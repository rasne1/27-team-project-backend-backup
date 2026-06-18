package com.ktdsuniversity.edu.common.email.web;

import java.util.Map;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ktdsuniversity.edu.common.email.service.EmailService;
import com.ktdsuniversity.edu.common.email.vo.request.EmailAuthenticationVO;

@RestController
@RequestMapping("/api/email")
public class EmailApiController {

    @Autowired
    private EmailService emailService;

    // 재현
    @PostMapping("/auth/{email}")
    public ResponseEntity<ResponseDTO> sendAuthenticationCode(@PathVariable String email) {
        boolean sendSuccess = this.emailService.sendAuthenticationCode(email);
        if (!sendSuccess) {
            return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("error", true, "message", "인증코드를 발송하지 못했습니다.")));
        }
        return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("error", false, "message", "인증코드를 발송했습니다.")));
    }

    @PostMapping("/auth/check")
    public ResponseEntity<ResponseDTO> checkAuthenticationCode(@RequestBody EmailAuthenticationVO emailAuthenticationVO) {
        try {
            this.emailService.checkAuthenticationCode(emailAuthenticationVO);
        } catch (Exception e) {
            return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("error", true, "message", "인증코드가 일치하지 않습니다.")));
        }
        return ResponseEntity.ok(new ResponseDTO(HttpStatus.OK.value(), Map.of("error", false, "message", "인증되었습니다.")));
    }
}
