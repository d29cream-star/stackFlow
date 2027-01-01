package com.kh.stackFlow.token;

import java.sql.Date;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.kh.stackFlow.auth.model.vo.CustomUserDetails;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;

@Component
public class TokenUtil {

	@Value("${jwt.secret}")
	private String secretKey;
	private SecretKey key;
	
	@PostConstruct
	public void init() {
		byte[] arr = Base64.getDecoder().decode(secretKey);
		this.key = Keys.hmacShaKeyFor(arr);
		
	}
	public String AccessToken(CustomUserDetails cud) {
		return createToken(cud, Duration.ofMinutes(15));
	}
	public String refreshToken(CustomUserDetails cud) {
		return createToken(cud, Duration.ofDays(1));
	}
	private String createToken(CustomUserDetails cud, Duration duration) {
		Instant now = Instant.now();
		return Jwts.builder()
				   .subject(cud.getUsername())
				   .issuedAt(Date.from(now))
				   .expiration(Date.from(now.plus(duration)))
				   .claim("memberName", cud.getMemberName())
				   .signWith(key)
				   .compact();
	}
	public Claims parseJwt(String token) {
		return Jwts.parser()
				   .verifyWith(key)
				   .build()
				   .parseSignedClaims(token)
				   .getPayload();
	}
	
}
