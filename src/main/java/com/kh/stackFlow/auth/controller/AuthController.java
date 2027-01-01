package com.kh.stackFlow.auth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.stackFlow.auth.model.dto.AuthRequestDto;
import com.kh.stackFlow.auth.model.dto.AuthResponseDto;
import com.kh.stackFlow.auth.model.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/members")
public class AuthController {

	private final AuthService authService;
	
	@PostMapping("/login")
	public ResponseEntity<AuthResponseDto> login(@Valid @RequestBody AuthRequestDto ard){
		return ResponseEntity.ok(authService.login(ard));
	}
}
