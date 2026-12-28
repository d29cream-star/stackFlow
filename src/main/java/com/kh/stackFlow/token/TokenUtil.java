package com.kh.stackFlow.token;

import lombok.Builder;
import lombok.Value;

@Value("${jwt.secret}")
@Builder
public class TokenUtil {

	private String accessToken;
	private String refreshToken;
	
	
	public static TokenUtil createAccessToken() {
		
	}
	
}
