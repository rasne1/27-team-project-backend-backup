package com.ktdsuniversity.edu.security.authenticate.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.ktdsuniversity.edu.domain.admin.dao.AdminDao;
import com.ktdsuniversity.edu.domain.admin.vo.AdminVO;
import com.ktdsuniversity.edu.domain.user.dao.UserDao;
import com.ktdsuniversity.edu.domain.user.vo.UserVO;
import com.ktdsuniversity.edu.exception.CustomAuthenticationException;
import com.ktdsuniversity.edu.security.authenticate.user.SecurityUser;

public class SecurityUserDetailsService implements UserDetailsService {

	private UserDao userDao;
	private AdminDao adminDao;

	public SecurityUserDetailsService(UserDao userDao, AdminDao adminDao) {
		this.userDao = userDao;
		this.adminDao = adminDao;
	}

	@Override
	public UserDetails loadUserByUsername(String usernameWithDelimiter) throws UsernameNotFoundException {
		String[] split = usernameWithDelimiter.split(":");
		String username = split[0];
		String userType = split[1];

		if (userType.equals("USER")) {
			UserVO user = this.userDao.selectUserById(username);
			if (user == null) {
				throw new UsernameNotFoundException("존재하지 않는 유저 아이디입니다.");
			}
			if (user.getUsrBlockYn().equals("Y")) {
				throw new CustomAuthenticationException("비밀번호 5회 이상 실패로 30분간 로그인 시도가 제한됩니다.", HttpStatus.UNAUTHORIZED);
			}
			List<String> userRole = this.userDao.selectUserRolesById(username);
			user.setRoles(userRole);
			return new SecurityUser(user);
		} else {
			AdminVO admin = this.adminDao.selectUserById(username);
			if (admin == null) {
				throw new UsernameNotFoundException("존재하지 않는 관리자 아이디입니다.");
			}
			List<String> adminRole = this.adminDao.selectAdminRolesById(username);
			admin.setRoles(adminRole);
			return new SecurityUser(admin);
		}
	}
}
