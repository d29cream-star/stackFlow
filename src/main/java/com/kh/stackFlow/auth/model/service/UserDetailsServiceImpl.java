package com.kh.stackFlow.auth.model.service;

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
		
		Member user = authMapper.loadUser(username).orElseThrow(() -> new UsernameNotFoundException("존재하지 않는 회원입니다."));
	
		return CustomUserDetails.from(user.getMemberNo(), user.getMemberId(), user.getMemberPwd(), user.getMemberName(),
				user.getRole(), user.getStatus(), user.getCreatedDate());
	}

}
