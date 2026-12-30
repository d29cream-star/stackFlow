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
public class ItemCodeDto {

	@NotBlank(message="필수 입력값입니다.")
	@Pattern(regexp="/^[0-9a-zA-z]&/")
	private String itemCode;
}
