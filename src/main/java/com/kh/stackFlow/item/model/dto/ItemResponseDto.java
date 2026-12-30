package com.kh.stackFlow.item.model.dto;

import java.sql.Date;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class ItemResponseDto {

	private Long itemNo;
	@NotBlank(message="필수 입력값입니다.")
	@Pattern(regexp="/^[0-9a-zA-z]&/")
	private String itemCode;
	@NotBlank(message="필수 입력값입니다.")
	@Pattern(regexp="^[a-zA-Z0-9가-힣~!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?\\s]+$")
	private String itemName;
	private String specification;
	private String uom;
	private Long createdBy;
	private Date createdDate;
}
