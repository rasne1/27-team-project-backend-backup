package com.ktdsuniversity.edu.common.email.service;

import com.ktdsuniversity.edu.common.email.vo.request.EmailAuthenticationVO;
import com.ktdsuniversity.edu.common.email.vo.response.SMTPTokenVO;

public interface EmailService {

	// 재현
	boolean sendAuthenticationCode(String email);

	void checkAuthenticationCode(EmailAuthenticationVO emailAuthenticationVO);

	// 태완
	void sendPasswordResetEmail(String email, String id, String userType, String token);

	SMTPTokenVO selectSmtpByToken(String token);

	int updateSmtpTokenUsed(String token);

	SMTPTokenVO validateAndGetToken(String token);

	void expireToken(String token);
}
