package com.kh.stackFlow.member.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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
public class MemberRequestDto {
	
	@NotBlank(message="필수 입력사항입니다.")
	@Pattern(regexp="^/[0-9a-zA-Z]*$/&", message="영어 숫자만 입력가능합니다.")
	@Size(min=4, max=10, message="4-10글자 입력 가능합니다.")
	private String memberId;
	@Pattern(regexp="^/[0-9a-zA-Z]*$/&", message="영어 숫자만 입력가능합니다.")
	@Size(min=4, max=10, message="4-10글자 입력 가능합니다.")
	@NotBlank(message="필수 입력사항입니다.")
	private String memberPwd;
	@Size(min=4, max=10, message="4-10글자 입력 가능합니다.")
	@NotBlank(message="필수 입력사항입니다.")
	private String memberName;



}
