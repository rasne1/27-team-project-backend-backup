package com.ktdsuniversity.edu.security.authenticate.handlers;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import com.ktdsuniversity.edu.common.email.service.EmailService;
import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.admin.dao.AdminDao;
import com.ktdsuniversity.edu.domain.admin.vo.AdminVO;
import com.ktdsuniversity.edu.domain.loginhistory.dao.LoginHistoryDao;
import com.ktdsuniversity.edu.domain.loginhistory.vo.LoginHistoryVO;
import com.ktdsuniversity.edu.domain.user.dao.UserDao;
import com.ktdsuniversity.edu.domain.user.vo.IpVO;
import com.ktdsuniversity.edu.domain.user.vo.UserVO;
import com.ktdsuniversity.edu.exception.CustomAuthenticationException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tools.jackson.databind.ObjectMapper;

@Component
public class LoginFailureHandler implements AuthenticationFailureHandler {

	@Autowired
	private UserDao userDao;

	@Autowired
	private AdminDao adminDao;

	@Autowired
	private EmailService authEmailService;

	@Autowired
	private LoginHistoryDao loginHistoryDao;

	private static final Logger logger = LoggerFactory.getLogger(LoginFailureHandler.class);

	@Override
	public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
			AuthenticationException exception) throws IOException, ServletException {

		String clientIp = request.getRemoteAddr();
		String enteredId = (String) request.getAttribute("enteredId");
		String userType = (String) request.getAttribute("userType");

		String errorMessage = "인증 과정에서 오류가 발생했습니다.";
		int httpStatus = HttpServletResponse.SC_UNAUTHORIZED; // 401

		try {
			if (exception instanceof CustomAuthenticationException customException) {
				throw customException;
			}

			if (exception instanceof InternalAuthenticationServiceException
					|| exception instanceof UsernameNotFoundException) {
				if (userType.equals("ADMIN")) {
					handleAdminIpLoginFailure(clientIp);
				} else {
					handleUserIpLoginFailure(clientIp);
				}
				errorMessage = "존재하지 않는 아이디입니다.";
			}

			else if (exception instanceof BadCredentialsException) {
				if (userType.equals("ADMIN")) {
					handleAdminPasswordFailure(enteredId);
				} else {
					handleUserPasswordFailure(enteredId);
				}
				errorMessage = "비밀번호가 일치하지 않습니다.";
			}
		} catch (CustomAuthenticationException e) {
			// handle 메서드 내부에서 터진 커스텀 예외 (403 or 423)
			errorMessage = e.getMessage();

			if (e.getHttpStatus() == HttpStatus.LOCKED) {
				httpStatus = HttpStatus.LOCKED.value();
			} else {
				httpStatus = HttpServletResponse.SC_FORBIDDEN; // 403
			}
		}

		try {
			LoginHistoryVO loginFailureHistory = new LoginHistoryVO();
			loginFailureHistory.setIpIp(clientIp);
			loginFailureHistory.setLhAttemptId(enteredId);
			loginFailureHistory.setLhUserType(userType);
			loginFailureHistory.setLhLoginResult("FAILURE");

			this.loginHistoryDao.insertLoginHistory(loginFailureHistory);
		} catch (Exception dbEx) {
			logger.error("로그인 실패 이력 적재 중 에러 발생:", dbEx);

		}
		response.setContentType("application/json;charset=UTF-8");

		Map<String, Object> responseBody = new HashMap<>();
		responseBody.put("message", errorMessage);

		ResponseDTO failureResponse = new ResponseDTO(httpStatus, responseBody);
		new ObjectMapper().writeValue(response.getWriter(), failureResponse);
	}

	private void handleAdminIpLoginFailure(String adminIp) {
		IpVO ipInfo = this.adminDao.selectIpInfoByIp(adminIp);
		if (ipInfo == null) {
			adminDao.insertInitialIpInfoByIp(adminIp);
			return;
		}

		LocalDateTime blockEndTime = ipInfo.getIpLoginFailDate().plusMinutes(30);
		if (ipInfo.getIpLoginBlockYn().equals("Y") && LocalDateTime.now().isBefore(blockEndTime)) {
			this.adminDao.updateIpBlockTimeByIp(adminIp);
			throw new CustomAuthenticationException("차단 해제 후 다시 로그인에 실패하여 30분간 로그인이 제한됩니다.", HttpStatus.FORBIDDEN);
		}

		int newFailCount = ipInfo.getIpLoginFailCount() + 1;

		if (newFailCount >= 5) {
			adminDao.updateStateToBlockByIp(adminIp, newFailCount);
			throw new CustomAuthenticationException("로그인 실패 5회 달성으로 인해 30분간 로그인이 차단됩니다.", HttpStatus.FORBIDDEN);
		} else {
			adminDao.updateIpFailCountByIp(adminIp, newFailCount);
		}
	}

	private void handleAdminPasswordFailure(String adminId) {
		this.adminDao.increaseUserFailCountById(adminId);
		AdminVO adminVO = this.adminDao.selectUserById(adminId);

		if (adminVO.getAdmLoginFailCount() >= 5) {
			String token = UUID.randomUUID().toString();
			this.adminDao.insertSMTP(token, adminVO.getAdmPkId());

			this.authEmailService.sendPasswordResetEmail(adminVO.getAdmEmail(), adminVO.getAdmId(), "admin", token);
			throw new CustomAuthenticationException("비밀번호 5회 실패. 등록된 메일로 재설정 링크를 전송했습니다.", HttpStatus.LOCKED);
		}
		throw new CustomAuthenticationException("비밀번호가 일치하지 않습니다.", HttpStatus.UNAUTHORIZED);
	}

	private void handleUserIpLoginFailure(String clientIp) {
		IpVO ipInfo = this.userDao.selectIpInfoByIp(clientIp);
		if (ipInfo == null) {
			userDao.insertInitialLoginFailIpInfoByIp(clientIp);
			throw new CustomAuthenticationException("존재하지 않는 아이디이거나 비밀번호가 틀렸습니다.", HttpStatus.UNAUTHORIZED);
		}

		LocalDateTime blockEndTime = ipInfo.getIpLoginFailDate().plusMinutes(30);
		if (ipInfo.getIpLoginBlockYn().equals("Y") && LocalDateTime.now().isBefore(blockEndTime)) {
			this.userDao.updateIpBlockTimeByIp(clientIp);
			throw new CustomAuthenticationException("차단 해제 후 다시 로그인에 실패하여 30분간 로그인이 제한됩니다.", HttpStatus.FORBIDDEN);
		}

		int newFailCount = ipInfo.getIpLoginFailCount() + 1;

		if (newFailCount >= 5) {
			userDao.updateStateToBlockByIp(clientIp, newFailCount);
			throw new CustomAuthenticationException("로그인 실패 5회 달성으로 인해 30분간 로그인이 차단됩니다.", HttpStatus.FORBIDDEN);
		} else {
			userDao.updateIpFailCountByIp(clientIp, newFailCount);
		}
	}

	private void handleUserPasswordFailure(String usrId) {
		this.userDao.increaseUserFailCountById(usrId);
		UserVO userVO = this.userDao.selectUserById(usrId);
		if (userVO.getUsrLoginFailCount() >= 5) {
			this.userDao.updateUserBlockStateById(usrId);
			throw new CustomAuthenticationException("비밀번호 5회 실패로 인해 계정이 잠겼습니다. 관리자에게 문의하세요.", HttpStatus.FORBIDDEN);
		}
		throw new CustomAuthenticationException("비밀번호가 일치하지 않습니다.", HttpStatus.UNAUTHORIZED);
	}
}
