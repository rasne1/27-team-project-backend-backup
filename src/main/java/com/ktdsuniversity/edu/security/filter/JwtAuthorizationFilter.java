package com.ktdsuniversity.edu.security.filter;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ktdsuniversity.edu.common.vo.ResponseDTO;
import com.ktdsuniversity.edu.domain.admin.vo.AdminVO;
import com.ktdsuniversity.edu.domain.user.vo.UserVO;
import com.ktdsuniversity.edu.security.authenticate.user.SecurityUser;
import com.ktdsuniversity.edu.security.provider.JwtProvider;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tools.jackson.databind.ObjectMapper;

public class JwtAuthorizationFilter extends OncePerRequestFilter {

	private static final Logger logger = LoggerFactory.getLogger(JwtAuthorizationFilter.class);

	private final JwtProvider jwtProvider;

	public JwtAuthorizationFilter(JwtProvider jwtProvider) {
		this.jwtProvider = jwtProvider;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String requestURI = request.getServletPath();

		if (requestURI.startsWith("/api/")) {
			String authorization = request.getHeader("Authorization");

			if (authorization != null && !authorization.isEmpty()) {
				try {
					Claims claims = jwtProvider.getClaims(authorization);

					String pkId = claims.get("pkId", String.class);
					String userId = claims.get("usrId", String.class);
					List<String> roles = claims.get("roles", List.class);
					String userType = claims.get("userType", String.class);

					SecurityUser securityUser;

					if ("ADMIN".equals(userType)) {
						AdminVO adminVO = new AdminVO();
						adminVO.setAdmPkId(pkId);
						adminVO.setAdmId(userId);
						adminVO.setRoles(roles);
						logger.debug("권한: {}", roles);
						securityUser = new SecurityUser(adminVO);
					} else {
						UserVO userVO = new UserVO();
						userVO.setUsrPkId(pkId);
						userVO.setUsrId(userId);
						userVO.setRoles(roles);
						logger.debug("권한: {}", roles);
						securityUser = new SecurityUser(userVO);
					}

					Authentication authToken = new UsernamePasswordAuthenticationToken(securityUser, null,
							securityUser.getAuthorities());
					SecurityContextHolder.getContext().setAuthentication(authToken);
				} catch (Exception e) {
					logger.debug("인증 권한 오류");

					Map<String, Object> responseBody = new HashMap<>();
					responseBody.put("message", "인증 권한이 없습니다");

					ResponseDTO failureResponse = new ResponseDTO(HttpStatus.UNAUTHORIZED.value(), responseBody);
					new ObjectMapper().writeValue(response.getWriter(), failureResponse);
					return;
				}
			}
		}
		filterChain.doFilter(request, response);
	}
}
