package com.kh.stackFlow.item.model.dto;

import java.sql.Date;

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

	private Long itemNo;
	private String itemCode;
	private String itemName;
	private String specification;
	private String uom;
	private String status;
	private Date createdDate;
	private String createdBy;
}
