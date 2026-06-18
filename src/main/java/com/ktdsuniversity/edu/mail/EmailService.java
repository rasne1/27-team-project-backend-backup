package com.ktdsuniversity.edu.mail;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {

	@Autowired
	private JavaMailSender mailSender;

	// 1대1 문의 답변 시 전송 될 데이터
	public void sendAdminNotification(String toEmail, String title, String qnaContent, String ansContent,
			String adminName) {
		MimeMessage message = mailSender.createMimeMessage();

		try {
			MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

			helper.setTo(toEmail);
			helper.setSubject(title);

			String htmlBody = """
					<div style="max-width: 600px; margin: 0 auto; padding: 20px; border: 1px solid #dee2e6;">
						<h2 style="color: #007bff;">1대1 문의 답변 안내</h2>
						<p>안녕하세요. SPS 플랫폼 관리자입니다.</p>
						<table style="width: 100%%; border-collapse: collapse;">
							<tr>
								<th style="background-color: #f8f9fa; border: 1px solid #dee2e6;">문의 내용</th>
								<td style="border: 1px solid #dee2e6; white-space: pre-wrap;">%s</td>
							</tr>
							<tr>
								<th style="background-color: #e7f1ff; border: 1px solid #dee2e6; color: #004085;">답변 내용</th>
								<td style="border: 1px solid #dee2e6; background-color: #f8f9fa; color: #004085;">%s</td>
							</tr>
						</table>
					</div>
					"""
					.formatted(qnaContent, ansContent);

			helper.setText(htmlBody, true);

			mailSender.send(message);

		} catch (Exception e) {
			// TODO : Exception 처리
			e.printStackTrace();
			// throw new SpsServerException("메일 발송에 실패했습니다. ", 500, e.getMessage());
		}
	}

	public void sendSurveyInviteEmail(String to, String svId) {
//		SimpleMailMessage message = new SimpleMailMessage();
//		message.setTo("yeomdh0302@gmail.com");
//		message.setSubject("설문 참여 안내");
//		message.setText(
//				"안녕하세요. 회원님\n\n" +
//						"설문에 참여해 주세요.\n" +
//						"아래 링크를 클릭하면 설문 참여 페이지로 이동합니다.\n\n" +
//						"http://192.168.211.15:5173/survey/" + svId + "\n\n" +
//						"감사합니다.");
//		mailSender.send(message);
		MimeMessage message = mailSender.createMimeMessage();
		MimeMessageHelper helper;
		try {
			helper = new MimeMessageHelper(message, true, "UTF-8");
			helper.setTo("yeomdh0302@gmail.com");
			helper.setSubject("설문 참여 안내");
			helper.setText(
					"안녕하세요. 회원님\n\n" +
							"설문에 참여해 주세요.\n" +
							"아래 링크를 클릭하면 설문 참여 페이지로 이동합니다.\n\n" +
							"http://192.168.211.15:5173/survey/" + svId + "\n\n" +
					"감사합니다.", true);
			helper.setFrom("kt.sps.manager@gmail.com", "SPS 로그인 관리자");
			mailSender.send(message);
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("이메일 발송 중 서버 에러가 발생했습니다.");
		}
	}

	public void sendDeleteNotification(String to, String usrName, String deleteReason) {
		try {
			SimpleMailMessage message = new SimpleMailMessage();
			message.setTo(to);
			message.setSubject("탈퇴 처리 안내");
			message.setText(
					"안녕하세요. " + usrName + " 님\n\n" +
							"회원님은 다음 사유로 탈퇴 처리되었음을 안내 드립니다.\n\n" +
							deleteReason + "\n\n" +
							"감사합니다.");
			mailSender.send(message);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void sendPasswordChangeNotification(String to, String usrId, String usrName, String temporaryPassword,
			String reason) {
		try {
			SimpleMailMessage message = new SimpleMailMessage();
			message.setTo(to);
			message.setSubject("임시 비밀번호 발급 안내");
			message.setText(
					"안녕하세요. " + usrName + " 님\n\n" +
							"관리자에 의해 임시 비밀번호가 발급되었습니다.\n\n" +
							"변경 사유: " + reason + "\n" +
							"아이디: " + usrId + "\n" +
							"임시 비밀번호: " + temporaryPassword + "\n\n" +
							"로그인 후 반드시 비밀번호를 변경해주세요.\n\n" +
							"감사합니다.");
			mailSender.send(message);
		} catch (Exception e) {
			throw new IllegalStateException("임시 비밀번호 메일 발송에 실패했습니다.", e);
		}
	}

}
