package com.kh.stackFlow.member.model.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.kh.stackFlow.member.model.vo.Member;

@Mapper
public interface MemberMapper {

	int findMemberId(String memberId);

	int insertMember(Member m);

	int changePassword(@Param(value="username") String username, @Param(value="newPassword") String newPassword);

	int deleteByPassword(String username);

}
