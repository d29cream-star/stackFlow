package com.kh.stackFlow.auth.model.vo;

import java.sql.Date;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CustomUserDetails implements UserDetails{

	private Long memberNo;
	private String username;
	private String password;
	private String memberName;
	private String status;
	private Date createdDate;
	private Collection<? extends GrantedAuthority> authorities;

	/*
	public static CustomUserDetails from(Long memberNo, String username, String password, String memberName,
		 String status, Date createdDate, Collection<? extends GrantedAuthority> authorities) {

		return CustomUserDetails.builder().memberNo(memberNo).username(username).password(password)
				.memberName(memberName).status(status).createdDate(createdDate)
				.authorities.iterator().next().getAuthority("LEVEL1").build();
	}*/


}
