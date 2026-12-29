package com.kh.stackFlow.member.model.dao;

import org.apache.ibatis.annotations.Mapper;

import com.kh.stackFlow.auth.model.vo.CustomUserDetails;
import com.kh.stackFlow.member.model.vo.Member;

@Mapper
public interface MemberMapper {

	int findMemberId(String memberId);

	int insertMember(Member m);

	int changePassword(CustomUserDetails cud);

}
