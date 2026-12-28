package com.kh.stackFlow.auth.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class AuthResponseDto {

	private String memberId;
	private String memberName;
	private String role;
	private String accessToken;
	private String refreshToken;


	public static AuthResponseDto create(String memberId, String memberName, String role, String accessToken, String refreshToken) {
		return AuthResponseDto.builder()
				              .memberId(memberId)
				              .memberName(memberName)
				              .role(role)
				              .accessToken(accessToken)
				              .refreshToken(refreshToken)
				              .build();
	}

}

