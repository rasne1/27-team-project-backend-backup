package com.ktdsuniversity.edu.common.email.dao;

import com.ktdsuniversity.edu.common.email.vo.AuthCodeVO;
import com.ktdsuniversity.edu.common.email.vo.request.EmailAuthenticationVO;
import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.common.email.vo.response.SMTPTokenVO;

@Mapper
public interface EmailDao {

	// 태완
	SMTPTokenVO selectSmtpByToken(String token);

	int updateSmtpTokenUsed(String token);

	// 재현
	int insertEmailAndAuthCode(EmailAuthenticationVO emailAuthCodeVO);

	AuthCodeVO selectAuthCodeByEmail(String email);

	int updateAuthCodeByEmail(String email);
}
