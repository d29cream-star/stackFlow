package com.kh.stackFlow.item.model.dto;

import java.sql.Date;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class ItemRequestDto {

	@NotNull(message="필수 입력값입니다.")
	private Long itemNo;
	@NotBlank(message="필수 입력값입니다.")
	@Pattern(regexp="/^[0-9a-zA-z]&/")
	private String itemCode;
	@NotBlank(message="필수 입력값입니다.")
	@Pattern(regexp="^[a-zA-Z0-9ㄱ-ㅎㅏ-ㅣ가-힣~!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?\\s]+$")
	private String itemName;
	private String specification;
	private String uom;
}
