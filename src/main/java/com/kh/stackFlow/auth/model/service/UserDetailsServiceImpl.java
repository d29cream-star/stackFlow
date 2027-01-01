package com.kh.stackFlow.auth.model.service;
import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.kh.stackFlow.auth.model.dao.AuthMapper;
import com.kh.stackFlow.auth.model.vo.CustomUserDetails;
import com.kh.stackFlow.member.model.vo.Member;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

	private final AuthMapper authMapper;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Member user = authMapper.login(username).orElseThrow(() -> new UsernameNotFoundException("존재하지 않는 회원입니다."));
	
		return CustomUserDetails.builder()
				                .username(user.getMemberId())
				                .password(user.getMemberPwd())
				                .memberName(user.getMemberName())
				                .status(user.getStatus())
				                .createdDate(user.getCreatedDate())
				                .authorities(List.of(new SimpleGrantedAuthority(user.getRole())))
				                .build();


}
	}