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
	
}
