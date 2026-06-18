package com.ktdsuniversity.edu.security.provider;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ktdsuniversity.edu.exception.CustomAuthenticationException;
import com.ktdsuniversity.edu.security.authenticate.user.SecurityUser;

public class UsernameAndPasswordAuthenticationProvider implements AuthenticationProvider {

	private final UserDetailsService userDetailsService;
	private final PasswordEncoder passwordEncoder;

	public UsernameAndPasswordAuthenticationProvider(UserDetailsService userDetailsService,
			PasswordEncoder passwordEncoder) {
		this.userDetailsService = userDetailsService;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
		String id = authentication.getName();

		UserDetails userDetails = null;
		try {
			userDetails = this.userDetailsService.loadUserByUsername(id);
		} catch (UsernameNotFoundException e) {
			throw new InternalAuthenticationServiceException("존재하지 않는 아이디입니다.", e);
		}

		if (userDetails instanceof SecurityUser securityUser && securityUser.getUserType().equals("USER")) {
			LocalDateTime expireDate = securityUser.getUserVO().getUsrLoginExpireDate();

			if (expireDate != null && LocalDateTime.now().isBefore(expireDate)) {
				String formattedExpireDate = expireDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
				throw new CustomAuthenticationException(
						"30분 제한 상태입니다. " + formattedExpireDate + "까지",
						HttpStatus.FORBIDDEN);
			}
		}

		if (!userDetails.isAccountNonLocked()) {
			throw new LockedException("아이디 또는 비밀번호가 일치하지 않습니다.");
		}

		String rawPassword = authentication.getCredentials().toString();

		if (!passwordEncoder.matches(rawPassword, userDetails.getPassword())) {
			throw new BadCredentialsException("아이디 또는 비밀번호가 일치하지 않습니다.");
		}

		return new UsernamePasswordAuthenticationToken(userDetails, userDetails.getPassword(),
				userDetails.getAuthorities());
	}

	@Override
	public boolean supports(Class<?> authentication) {
		return authentication.equals(UsernamePasswordAuthenticationToken.class);
	}

}
