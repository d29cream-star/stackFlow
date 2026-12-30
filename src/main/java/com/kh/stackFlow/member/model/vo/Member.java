package com.kh.stackFlow.member.model.vo;

import java.sql.Date;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Member {

	private Long memberNo;
	private String memberId;
	private String memberPwd;
	private String memberName;
	private String role;
	private String status;
	private Date createdDate;


	public static Member create(String memberId, String memberPwd, String memberName) {
		return Member.builder()
	                 .memberId(memberId)
	                 .memberPwd(memberPwd)
	                 .memberName(memberName)
	                 .role("ROLE_LEVEL1")
	                 .build();
}
}
