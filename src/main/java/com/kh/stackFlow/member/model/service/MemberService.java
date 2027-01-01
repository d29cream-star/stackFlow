package com.kh.stackFlow.member.model.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kh.stackFlow.auth.model.vo.CustomUserDetails;
import com.kh.stackFlow.exception.DuplicateMemberIdException;
import com.kh.stackFlow.exception.FailDeleteException;
import com.kh.stackFlow.exception.FailInsertException;
import com.kh.stackFlow.exception.FailUpdateException;
import com.kh.stackFlow.exception.MismatchPasswordException;
import com.kh.stackFlow.member.model.dao.MemberMapper;
import com.kh.stackFlow.member.model.dto.MemberRequestDto;
import com.kh.stackFlow.member.model.dto.PasswordDto;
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
		if (count > 0) {
			throw new DuplicateMemberIdException("중복된 아이디 입니다.");
		} else {

			Member m = Member.create(mrd.getMemberId(), passwordEncoder.encode(mrd.getMemberPwd()),
					mrd.getMemberName());
			int result = memberMapper.insertMember(m);
			if (result < 1) {
				throw new FailInsertException("회원가입에 실패했습니다.");
			}
		}

	}

	@Transactional
	public void changePassword(CustomUserDetails cud, UpdatePasswordDto upd) {
		checkPassword(cud, upd.getMemberPwd());

		String newPassword = passwordEncoder.encode(upd.getNewPwd());
		int result = memberMapper.changePassword(cud.getUsername(), newPassword);

		if (result < 1) {
			throw new FailUpdateException("변경에 실패했습니다.");
		}

	}

	@Transactional
	public void deleteByPassword(CustomUserDetails cud, PasswordDto password) {
		checkPassword(cud, password.getMemberPwd());
		int result = memberMapper.deleteByPassword(cud.getUsername());
		if (result > 1) {
			throw new FailDeleteException("탈퇴에 실패했습니다.");
		}

	}

	private void checkPassword(CustomUserDetails cud, String memberPwd) {
		if (!passwordEncoder.matches(memberPwd, cud.getPassword())) {
			throw new MismatchPasswordException("비밀번호가 일치하지 않습니다.");
		}
	}

}
