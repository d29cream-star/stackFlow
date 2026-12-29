package com.kh.stackFlow.member.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.stackFlow.auth.model.vo.CustomUserDetails;
import com.kh.stackFlow.member.model.dto.MemberRequestDto;
import com.kh.stackFlow.member.model.dto.PasswordDto;
import com.kh.stackFlow.member.model.dto.UpdatePasswordDto;
import com.kh.stackFlow.member.model.service.MemberService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/members")
public class MemberController {

	private final MemberService memberService;
	
	@PostMapping
	public ResponseEntity<Void> insertMember(@Valid @RequestBody MemberRequestDto mrd){
		memberService.insertMember(mrd);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}
	@GetMapping("/me")
	public ResponseEntity<?> me(@AuthenticationPrincipal CustomUserDetails cud){
		return ResponseEntity.ok(Map.of("memberId", cud.getUsername(),
										"memberName", cud.getMemberName(),
										"role", cud.getAuthorities().iterator().next().getAuthority()));
	}
	@PatchMapping
	public ResponseEntity<Void> changePassword(@AuthenticationPrincipal CustomUserDetails cud,
											@Valid @RequestBody UpdatePasswordDto upd){
		memberService.changePassword(cud, upd);
		return ResponseEntity.ok().build();
	}

	@DeleteMapping
	public ResponseEntity<Void> deleteByPassword(@AuthenticationPrincipal CustomUserDetails cud,
												@Valid @RequestBody PasswordDto password){
		memberService.deleteByPassword(cud, password);
		return ResponseEntity.noContent().build();
	}
	
	
}
