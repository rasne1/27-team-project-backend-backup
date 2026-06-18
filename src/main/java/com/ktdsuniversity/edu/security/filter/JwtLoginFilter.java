package com.ktdsuniversity.edu.security.filter;

import java.io.IOException;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ktdsuniversity.edu.common.account.vo.request.LoginVO;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tools.jackson.databind.ObjectMapper;

public class JwtLoginFilter extends OncePerRequestFilter {

	private final AuthenticationManager authenticationManager;
	private final AuthenticationSuccessHandler successHandler;
	private final AuthenticationFailureHandler failureHandler;

	public JwtLoginFilter(AuthenticationManager authenticationManager, AuthenticationSuccessHandler successHandler,
			AuthenticationFailureHandler failureHandler) {
		this.authenticationManager = authenticationManager;
		this.successHandler = successHandler;
		this.failureHandler = failureHandler;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String uri = request.getRequestURI();

		if (!uri.equals("/api/user/login") && !uri.equals("/api/admin/login")) {
			filterChain.doFilter(request, response);
			return;
		}

		try {
			LoginVO loginVO = new ObjectMapper().readValue(request.getInputStream(), LoginVO.class);
			String userType = uri.equals("/api/admin/login") ? "ADMIN" : "USER";

			request.setAttribute("enteredId", loginVO.getUsrId());
			request.setAttribute("userType", userType);

			UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
					loginVO.getUsrId() + ":" + userType, loginVO.getUsrPassword());

			Authentication authentication = this.authenticationManager.authenticate(authenticationToken);

			this.successHandler.onAuthenticationSuccess(request, response, authentication);
		} catch (AuthenticationException e) {
			this.failureHandler.onAuthenticationFailure(request, response, e);
		}
	}
}