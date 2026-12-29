package com.kh.stackFlow.auth.model.dao;

import java.util.Optional;

import org.apache.ibatis.annotations.Mapper;

import com.kh.stackFlow.member.model.vo.Member;

@Mapper
public interface AuthMapper {

	Optional<Member>loadUser(String username);

	
}
