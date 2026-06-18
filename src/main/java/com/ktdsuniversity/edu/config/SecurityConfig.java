package com.ktdsuniversity.edu.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import com.ktdsuniversity.edu.domain.admin.dao.AdminDao;
import com.ktdsuniversity.edu.domain.user.dao.UserDao;
import com.ktdsuniversity.edu.security.authenticate.handlers.LoginFailureHandler;
import com.ktdsuniversity.edu.security.authenticate.handlers.LoginSuccessHandler;
import com.ktdsuniversity.edu.security.authenticate.service.SecurityUserDetailsService;
import com.ktdsuniversity.edu.security.filter.JwtAuthorizationFilter;
import com.ktdsuniversity.edu.security.filter.JwtLoginFilter;
import com.ktdsuniversity.edu.security.provider.JwtProvider;
import com.ktdsuniversity.edu.security.provider.UsernameAndPasswordAuthenticationProvider;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

	@Autowired
	private UserDao userDao;

	@Autowired
	private AdminDao adminDao;

	@Autowired
	private JwtProvider jwtProvider;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private LoginSuccessHandler loginSuccessHandler;

	@Autowired
	private LoginFailureHandler loginFailureHandler;

	@Autowired
	private AuthenticationConfiguration authenticationConfiguration;

	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration)
			throws Exception {
		return authenticationConfiguration.getAuthenticationManager();
	}

	@Bean
	UserDetailsService userDetailsService() {
		return new SecurityUserDetailsService(userDao, adminDao);
	}

	@Bean
	UsernameAndPasswordAuthenticationProvider usernameAndPasswordAuthenticationProvider(
			UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
		return new UsernameAndPasswordAuthenticationProvider(userDetailsService, passwordEncoder);
	}

	@Bean
	JwtLoginFilter jwtLoginFilter(AuthenticationManager authenticationManager) {
		return new JwtLoginFilter(authenticationManager, loginSuccessHandler, loginFailureHandler);
	}

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable()).cors(corsConfigurer -> {
			CorsConfigurationSource source = (request) -> {
				CorsConfiguration config = new CorsConfiguration();

				config.addAllowedOrigin("http://localhost:5173");
				config.addAllowedOrigin("http://192.168.227.1:5173"); // 김태완
				config.addAllowedOrigin("http://192.168.211.16:5173"); // 김도현
				config.addAllowedOrigin("http://192.168.211.23:5173"); // 오현석
				config.addAllowedOrigin("http://192.168.211.15:5173"); // 염동훈
				config.addAllowedOrigin("http://192.168.206.7:5173"); // 최현종
				config.addAllowedOrigin("http://192.168.0.107:5173"); // 박범근
				config.addAllowedOrigin("http://192.168.0.116:5173"); // 박범근
				config.addAllowedOrigin("http://192.168.211.18:5173"); // 신유철
				config.addAllowedOrigin("http://192.168.0.121:5173"); // 박재현

				config.addAllowedMethod("*");
				config.addAllowedHeader("*");
				return config;
			};
			corsConfigurer.configurationSource(source);
		})

				// 세션 정책을 STATELESS로 설정 (JWT 방식 사용)
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

				.formLogin(formLogin -> formLogin.disable()).httpBasic(basic -> basic.disable());

		http.authenticationProvider(usernameAndPasswordAuthenticationProvider(userDetailsService(), passwordEncoder));

		AuthenticationManager manager = authenticationManager(authenticationConfiguration);
		http.addFilterBefore(jwtLoginFilter(manager), UsernamePasswordAuthenticationFilter.class);
		http.addFilterBefore(new JwtAuthorizationFilter(jwtProvider), UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}
}
