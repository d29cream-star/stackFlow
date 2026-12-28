package com.kh.stackFlow.token;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.kh.stackFlow.auth.model.vo.CustomUserDetails;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TokenService {

	private final TokenUtil tokenUtil;
	public Map<String, String> getTokens(CustomUserDetails cud){
		return Map.of("accessToken", tokenUtil.AccessToken(cud),
				      "refreshToken", tokenUtil.refreshToken(cud));
					
	}
	

}
