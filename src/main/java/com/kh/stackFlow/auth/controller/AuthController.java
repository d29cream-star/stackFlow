package com.kh.stackFlow.auth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.stackFlow.auth.model.service.AuthService;
import com.kh.stackFlow.auth.modle.dto.AuthRequestDto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/members")
public class AuthController {

	private final AuthService authService;
	
	@PostMapping("/login")
	public ResponseEntity<Void> login(@Valid @RequestBody AuthRequestDto ard){
		authService.login(ard);
		return ResponseEntity.ok(null);
	}
}
