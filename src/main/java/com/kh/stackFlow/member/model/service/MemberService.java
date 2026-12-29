package com.kh.stackFlow.member.model.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kh.stackFlow.auth.model.vo.CustomUserDetails;
import com.kh.stackFlow.exception.DuplicateMemberIdException;
import com.kh.stackFlow.exception.FailInsertException;
import com.kh.stackFlow.exception.MismatchPasswordException;
import com.kh.stackFlow.member.model.dao.MemberMapper;
import com.kh.stackFlow.member.model.dto.MemberRequestDto;
import com.kh.stackFlow.member.model.dto.UpdatePasswordDto;
import com.kh.stackFlow.member.model.vo.Member;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {

	private final MemberMapper memberMapper;
	private final PasswordEncoder passwordEncoder;

	@Transactional
	public void insertMember(MemberRequestDto mrd) {
		int count = memberMapper.findMemberId(mrd.getMemberId());
		if(count > 1) {
			throw new DuplicateMemberIdException("중복된 아이디 입니다.");
		}
		Member m = Member.create(mrd.getMemberId(), passwordEncoder.encode(mrd.getMemberPwd()), mrd.getMemberName());
		int result = memberMapper.insertMember(m);
		if(result < 1) {
			throw new FailInsertException("회원가입에 실패했습니다.");
		}
		
	}
	@Transactional
	public void changePassword(CustomUserDetails cud, UpdatePasswordDto upd) {
		if(!passwordEncoder.matches(upd.getMemberPwd(), cud.getMemberPwd())) {
			throw new MismatchPasswordException("비밀번호가 일치하지 않습니다.");
		}
		memberMapper.changePassword(cud);
		
		
	}
	

}
