package com.ktdsuniversity.edu.security.authenticate.user;

import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.ktdsuniversity.edu.domain.admin.vo.AdminVO;
import com.ktdsuniversity.edu.domain.user.vo.UserVO;

public class SecurityUser implements UserDetails {

	private static final long serialVersionUID = -3212556324595724772L;

	private UserVO userVO;
	private AdminVO adminVO;

	private final String userType;

	public SecurityUser(UserVO userVO) {
		this.userVO = userVO;
		this.userType = "USER";
	}

	public SecurityUser(AdminVO adminVO) {
		this.adminVO = adminVO;
		this.userType = "ADMIN";
	}

	public String getPkId() {
		return userType.equals("ADMIN") ? this.adminVO.getAdmPkId() : this.userVO.getUsrPkId();
	}

	public UserVO getUserVO() {
		return this.userVO;
	}

	public AdminVO getAdminVO() {
		return this.adminVO;
	}

	public String getUserType() {
		return this.userType;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		List<String> roles = userType.equals("ADMIN") ? this.adminVO.getRoles() : this.userVO.getRoles();
		if (roles == null) {
			return List.of();
		}
		return roles.stream().map((role) -> new SimpleGrantedAuthority("ROLE_" + role)).toList();
	}

	@Override
	public @Nullable String getPassword() {
		return userType.equals("ADMIN") ? this.adminVO.getAdmPassword() : this.userVO.getUsrPassword();
	}

	@Override
	public String getUsername() {
		return userType.equals("ADMIN") ? this.adminVO.getAdmId() : this.userVO.getUsrId();
	}

	@Override
	public boolean isAccountNonExpired() {
		return UserDetails.super.isAccountNonExpired();
	}

	@Override
	public boolean isAccountNonLocked() {
		if (userType.equals("ADMIN")) {
			return true; // 관리자는 계정 잠금이 없음
		}
		return this.userVO.getUsrBlockYn().equals("N");
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return UserDetails.super.isCredentialsNonExpired();
	}

	@Override
	public boolean isEnabled() {
		return UserDetails.super.isEnabled();
	}
}
