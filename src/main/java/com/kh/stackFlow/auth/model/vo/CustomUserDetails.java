package com.kh.stackFlow.auth.model.vo;

import java.sql.Date;
import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CustomUserDetails {


	private Long memberNo;
	private String memberId;
	private String memberPwd;
	private String memberName;
	private String role;
	private String status;
	private Date createdDate;
	private Collection<? extends GrantedAuthority> authorities;
	
	public CustomUserDetails from(Long memberNo, String memberId, String memberPwd, 
								  String memberName, String role, String status,
								  Date createdDate, Collection<? extends GrantedAuthority> authorities) {
		return CustomUserDetails.builder()
				                .memberNo(memberNo)
				                .memberId(memberId)
				                .memberPwd(memberPwd)
				                .memberName(memberName)
				                .role(role)
				                .build();
	}
	
}
