package com.kh.stackFlow.auth.model.service;

import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

import com.kh.stackFlow.auth.model.dto.AuthRequestDto;
import com.kh.stackFlow.auth.model.dto.AuthResponseDto;
import com.kh.stackFlow.auth.model.vo.CustomUserDetails;
import com.kh.stackFlow.exception.CustomAuthenticationException;
import com.kh.stackFlow.token.TokenService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

	private final AuthenticationManager authenticationManager;
	private final TokenService tokenService;
	
	public AuthResponseDto login(AuthRequestDto ard) {
		Authentication auth = null;
		try{
			auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(ard.getMemberId(), ard.getMemberPwd()));
		}catch(AuthenticationException e) {
			e.printStackTrace();
			throw new CustomAuthenticationException("아이디 또는 비밀번호가 일치하지 않습니다.");
		}
		
		CustomUserDetails user = (CustomUserDetails)auth.getPrincipal();
		log.info("로그인에 성공한 회원의 아이디 : {}, 이름 : {}", user.getUsername(), user.getMemberName());
	
		
		Map<String, String> tokens = tokenService.getTokens(user);
		return AuthResponseDto.create(user.getUsername()
				                    , user.getMemberName()
				                    , user.getAuthorities().iterator().next().getAuthority() 
				                    , tokens.get("accessToken")
				                    , tokens.get("refreshToken"));
	
	}

}
