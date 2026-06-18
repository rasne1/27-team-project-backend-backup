package com.ktdsuniversity.edu.security.authenticate.handlers;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.admin.dao.AdminDao;
import com.ktdsuniversity.edu.domain.loginhistory.dao.LoginHistoryDao;
import com.ktdsuniversity.edu.domain.loginhistory.vo.LoginHistoryVO;
import com.ktdsuniversity.edu.domain.user.dao.UserDao;
import com.ktdsuniversity.edu.security.authenticate.user.SecurityUser;
import com.ktdsuniversity.edu.security.provider.JwtProvider;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tools.jackson.databind.ObjectMapper;

@Component
public class LoginSuccessHandler implements AuthenticationSuccessHandler {

	@Autowired
	private JwtProvider jwtProvider;

	@Autowired
	private UserDao userDao;

	@Autowired
	private AdminDao adminDao;

	@Autowired
	private LoginHistoryDao loginHistoryDao;

	private static final Logger logger = LoggerFactory.getLogger(LoginSuccessHandler.class);

	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException, ServletException {
		SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
		String clientIp = request.getRemoteAddr();
		String username = securityUser.getUsername();
		String userType = securityUser.getUserType();

		try {
			if (userType.equals("ADMIN")) {
				this.adminDao.resetIpFailCountByIp(clientIp);
				this.adminDao.resetUserFailCountById(username, clientIp);
			} else {
				this.userDao.resetIpFailCountByIp(clientIp);
				this.userDao.resetUserFailCountById(username, clientIp);
			}
			String token = this.jwtProvider.createToken(securityUser, Duration.ofHours(3));

			LoginHistoryVO loginSuccessHistory = new LoginHistoryVO();
			loginSuccessHistory.setIpIp(clientIp);
			loginSuccessHistory.setLhAttemptId(username);
			loginSuccessHistory.setLhUserType(userType);
			loginSuccessHistory.setLhLoginResult("SUCCESS");

			if (userType.equals("ADMIN")) {
				loginSuccessHistory.setAdmPkId(securityUser.getAdminVO().getAdmPkId());
			} else {
				loginSuccessHistory.setUsrPkId(securityUser.getUserVO().getUsrPkId());
			}
			this.loginHistoryDao.insertLoginHistory(loginSuccessHistory);

			Map<String, Object> responseBody = new HashMap<>();
			responseBody.put("token", token);

			if ("USER".equals(userType)) {
				responseBody.put("isPasswordReset", securityUser.getUserVO().getUsrIsPasswordReset());
			}

			ResponseDTO successResponse = new ResponseDTO(HttpStatus.OK.value(), responseBody);
			new ObjectMapper().writeValue(response.getWriter(), successResponse);
		} catch (Exception e) {
			try {
				LoginHistoryVO loginFailureHistory = new LoginHistoryVO();
				loginFailureHistory.setIpIp(clientIp);
				loginFailureHistory.setLhAttemptId(username);
				loginFailureHistory.setLhUserType(userType);
				loginFailureHistory.setLhLoginResult("FAILURE");

				if (userType.equals("ADMIN")) {
					loginFailureHistory.setAdmPkId(securityUser.getAdminVO().getAdmPkId());
				} else {
					loginFailureHistory.setUsrPkId(securityUser.getUserVO().getUsrPkId());
				}
				this.loginHistoryDao.insertLoginHistory(loginFailureHistory);
			} catch (Exception dbEx) {
				logger.error("토큰 생성 실패 이력 적재 중 에러 발생:", dbEx);
			}
			Map<String, Object> responseBody = new HashMap<>();
			responseBody.put("message", "서버 내부에서 토큰 생성 중 오류가 발생했습니다.");

			ResponseDTO failureResponse = new ResponseDTO(HttpStatus.INTERNAL_SERVER_ERROR.value(), responseBody);
			new ObjectMapper().writeValue(response.getWriter(), failureResponse);
		}
	}
}
