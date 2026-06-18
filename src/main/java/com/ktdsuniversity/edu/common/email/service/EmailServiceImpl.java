package com.ktdsuniversity.edu.common.email.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ktdsuniversity.edu.common.email.dao.EmailDao;
import com.ktdsuniversity.edu.common.email.vo.AuthCodeVO;
import com.ktdsuniversity.edu.common.email.vo.request.EmailAuthenticationVO;
import com.ktdsuniversity.edu.common.email.vo.response.SMTPTokenVO;
import com.ktdsuniversity.edu.exception.ApiException;
import com.ktdsuniversity.edu.exception.BusinessAuthenticationException;
import com.ktdsuniversity.edu.utils.RandomCodeUtil;

import jakarta.mail.internet.MimeMessage;

@Service
public class EmailServiceImpl implements EmailService {

	@Autowired
	private EmailDao emailDao;

	@Autowired
	private JavaMailSender mailSender;

	@Autowired
	private PasswordEncoder passwordEncoder;

	// 재현
	@Override
	public boolean sendAuthenticationCode(String email) {
		try {
			MimeMessage message = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

			helper.setTo(email);
			helper.setSubject("sps 인증코드 안내");

			String authCode = RandomCodeUtil.generateRandomCode();

			String htmlContent = "<div style='font-family: sans-serif; max-width: 600px; margin: 0 auto; padding: 20px; border: 1px solid #e0e0e0; border-radius: 8px; color: #333333; line-height: 1.6;'>"
					+ "  <h2 style='color: #4A90E2; font-size: 22px; margin-bottom: 20px; text-align: center;'>sps 방문을 환영합니다!</h2>"
					+ "  <p style='font-size: 15px;'>안녕하세요,</p>"
					+ "  <p style='font-size: 15px;'>요청하신 회원가입(또는 서비스 이용)을 위해 아래의 인증 코드를 화면에 입력해 주세요.</p>"
					+ "  <div style='background-color: #f8f9fa; border: 1px solid #dee2e6; border-radius: 6px; padding: 15px; text-align: center; margin: 25px 0;'>"
					+ "    <span style='font-size: 13px; color: #6c757d; display: block; margin-bottom: 5px;'>인증 코드 안내</span>"
					+ "    <strong style='font-size: 26px; color: #212529; letter-spacing: 4px;'>" + authCode
					+ "</strong>" + "  </div>"
					+ "  <ul style='font-size: 13px; color: #666666; padding-left: 20px; margin-bottom: 25px;'>"
					+ "    <li>대소문자를 구분하여 입력해 주세요.</li>"
					+ "    <li>해당 코드는 <span style='color: #D93838'>5분 동안 유효</span>합니다. 시간 내에 입력해 주세요.</li>"
					+ "    <li>인증 코드는 타인과 공유하지 않도록 주의하시기 바랍니다.</li>" + "  </ul>"
					+ "  <hr style='border: 0; border-top: 1px solid #e0e0e0; margin-bottom: 15px;'>"
					+ "  <p style='font-size: 12px; color: #999999; text-align: center;'>"
					+ "    본인이 요청한 작업이 아니라면 메일을 무시하시거나 "
					+ "    <a href='mailto:kt.sps.manager@gmail.com' style='color: #4A90E2; text-decoration: none;'>kt.sps.manager@gmail.com</a>으로 알려주시기 바랍니다.<br>"
					+ "    &copy; sps Team. All rights reserved." + "  </p>" + "</div>";

			helper.setText(htmlContent, true);

			mailSender.send(message);

			EmailAuthenticationVO emailAuthCodeVO = new EmailAuthenticationVO();
			emailAuthCodeVO.setEmail(email);

			authCode = passwordEncoder.encode(authCode);
			emailAuthCodeVO.setAuthCode(authCode);

			int insertSuccess = this.emailDao.insertEmailAndAuthCode(emailAuthCodeVO);
			// TODO db에 저장시키기만 했음

			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public void checkAuthenticationCode(EmailAuthenticationVO emailAuthenticationVO) {

		AuthCodeVO authCodeVO = this.emailDao.selectAuthCodeByEmail(emailAuthenticationVO.getEmail());
		if (authCodeVO == null) {
			throw new ApiException(HttpStatus.OK.value(), "인증코드를 확인할 수 없습니다. 다시 시도해주세요");
		}

		DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		LocalDateTime now = LocalDateTime.now();
		LocalDateTime expiredDate = LocalDateTime.parse(authCodeVO.getAuthExpiredDate(), dateFormat);
		if (now.isAfter(expiredDate)) {
			throw new ApiException(HttpStatus.OK.value(), "인증코드가 만료되었습니다. 다시 인증해주세요.");
		}

		if (this.passwordEncoder.matches(emailAuthenticationVO.getAuthCode(), authCodeVO.getAuthCode())) {
			this.emailDao.updateAuthCodeByEmail(emailAuthenticationVO.getEmail());
		} else {
			throw new ApiException(HttpStatus.OK.value(), "인증코드가 일치하지 않습니다. 인증코드를 확인해주세요");
		}
	}

	// 태완
	@Override
	public void sendPasswordResetEmail(String email, String id, String userType, String token) {

		MimeMessage message = mailSender.createMimeMessage();

		try {
			MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
			if (email == null) {
				email = "pjhyoun01@gmail.com";
			}
			helper.setTo(email);
			helper.setSubject("[SPS 플랫폼] 비밀번호 재설정 안내 메일입니다.");

			String resetLink = "http://192.168.0.117:5173/" + userType + "/changePassword?token=" + token;

			String htmlBody = """
					<div style="max-width: 600px; margin: 0 auto; padding: 30px; border: 1px solid #dee2e6; font-family: 'Malgun Gothic', sans-serif;">
					    <h2 style="color: #4A90E2; margin-bottom: 20px; font-weight: bold;">비밀번호 재설정 안내</h2>
					    <p style="font-size: 15px; color: #333333;">안녕하세요, SPS 플랫폼 사용자님.</p>
					    <p style="font-size: 14px; color: #666666; line-height: 1.6;">
					        요청하신 계정(<strong>%s</strong>)의 비밀번호 재설정을 위한 인증 링크를 안내해 드립니다.<br/>
					        아래의 <strong>'비밀번호 변경하기'</strong> 버튼을 클릭하여 새로운 비밀번호를 설정해 주세요.
					    </p>

					    <div style="text-align: center; margin: 30px 0;">
					        <a href="%s" style="background-color: #007bff; color: white; padding: 12px 30px; text-decoration: none; font-weight: bold; border-radius: 4px; display: inline-block;">비밀번호 변경하기</a>
					    </div>

					    <hr style="border: none; border-top: 1px solid #dee2e6; margin: 20px 0;"/>
					    <p style="font-size: 12px; color: #999999; line-height: 1.4; text-align: center;">
					        ※ 본 링크는 보안을 위해 발송 시점으로부터 <strong>5일간만 유효</strong>하며, 1회 사용 시 즉시 만료됩니다.<br/>
					        ※ 본인이 요청하지 않은 경우, 본 메일을 즉시 무시하고 관리자에게 문의해 주세요.
					    </p>
					    <hr style='border: 0; border-top: 1px solid #e0e0e0; margin-bottom: 15px;'>
					     <p style='font-size: 12px; color: #999999; text-align: center;'>
					       본인이 요청한 작업이 아니라면 메일을 무시하시거나
					       <a href='mailto:kt.sps.manager@gmail.com' style='color: #4A90E2; text-decoration: none;'>kt.sps.manager@gmail.com</a>으로 알려주시기 바랍니다.<br>
					       &copy; sps Team. All rights reserved.
					     </p>
					</div>
					"""
					.formatted(id, resetLink);

			// true로 줘야 HTML 태그가 정상 렌더링된다.
			helper.setText(htmlBody, true);

			helper.setFrom("kt.sps.manager@gmail.com", "SPS 로그인 관리자");

			mailSender.send(message);
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("이메일 발송 중 서버 에러가 발생했습니다.");
		}
	}

	@Override
	public SMTPTokenVO selectSmtpByToken(String token) {
		return this.emailDao.selectSmtpByToken(token);
	}

	@Override
	public int updateSmtpTokenUsed(String token) {
		return this.emailDao.updateSmtpTokenUsed(token);
	}

	@Override
	public SMTPTokenVO validateAndGetToken(String token) {
		SMTPTokenVO smtpTokenVO = this.selectSmtpByToken(token);

		if (smtpTokenVO == null) {
			throw new BusinessAuthenticationException("유효하지 않거나 존재하지 않는 인증 링크입니다.", HttpStatus.BAD_REQUEST);
		}

		if ("Y".equals(smtpTokenVO.getSmtpUseYN())) {
			throw new BusinessAuthenticationException("이미 사용 완료된 인증 링크입니다. 다시 재설정을 요청해 주세요.", HttpStatus.BAD_REQUEST);
		}

		if (smtpTokenVO.getSmtpExpireDate() != null && smtpTokenVO.getSmtpExpireDate().isBefore(LocalDateTime.now())) {
			throw new BusinessAuthenticationException("인증 링크의 유효기간(5일)이 만료되었습니다. 다시 요청해 주세요.", HttpStatus.BAD_REQUEST);
		}

		return smtpTokenVO;
	}

	@Override
	public void expireToken(String token) {
		this.updateSmtpTokenUsed(token);
	}
}