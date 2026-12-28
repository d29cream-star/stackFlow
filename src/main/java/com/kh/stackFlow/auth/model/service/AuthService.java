package com.kh.stackFlow.auth.model.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.token.TokenService;
import org.springframework.stereotype.Service;

import com.kh.stackFlow.auth.modle.dto.AuthRequestDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

	private AuthenticationManager authenticationManager;
	private TokenService tokenService;
	
	public void login(AuthRequestDto ard) {
	Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(ard.getMemberId(), ard.getMemberPwd()));
	
	
	
	
	//matches
	}

}
