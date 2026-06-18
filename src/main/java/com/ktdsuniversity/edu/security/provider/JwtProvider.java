package com.ktdsuniversity.edu.security.provider;

import java.time.Duration;
import java.util.Date;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ktdsuniversity.edu.security.authenticate.user.SecurityUser;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtProvider {

	private final String jwtIssuer;
	private final SecretKey key;

	public JwtProvider(@Value("${app.jwt.secret-key}") String jwtSecretKey,
			@Value("${app.jwt.issuer}") String jwtIssuer) {
		this.jwtIssuer = jwtIssuer;
		this.key = Keys.hmacShaKeyFor(jwtSecretKey.getBytes());
	}

	public String createToken(SecurityUser securityUser, Duration expiredAt) {
		Date issueTime = new Date();
		Date expiryDate = new Date(issueTime.getTime() + expiredAt.toMillis());

		String username = securityUser.getUsername();
		String userType = securityUser.getUserType();
		String isPasswordReset = "USER".equals(userType) ? securityUser.getUserVO().getUsrIsPasswordReset() : "N";
		String pkId = securityUser.getPkId();

		List<String> roles = securityUser.getAuthorities().stream()
				.map(auth -> auth.getAuthority().replace("ROLE_", "")).toList();

		return Jwts.builder().header().add("typ", "JWT").and().issuer(jwtIssuer).subject(username + "_token")
				.claim("pkId", pkId)
				.claim("usrId", username)
				.claim("roles", roles)
				.claim("userType", userType)
				.claim("isPasswordReset", isPasswordReset)
				.issuedAt(issueTime)
				.expiration(expiryDate).signWith(key).compact();
	}

	public Claims getClaims(String jwt) {

		return Jwts.parser().verifyWith(key).requireIssuer(jwtIssuer).build().parseSignedClaims(jwt).getPayload();

	}
}
