package com.kh.stackFlow.item.model.vo;

import java.sql.Date;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Item {

	private Long itemNo;
	private String itemCode;
	private String itemName;
	private String specification;
	private String uom;
	private String status;
	private Long createdBy;
	private Date createdDate;
	
	
	public static Item create(Long itemNo, String itemCode, String itemName, String specification,
			String uom, String status, Long createdBy,Date createdDate) {
		return Item.builder()
				   .itemNo(itemNo)
				   .itemCode(itemCode)
				   .itemName(itemName)
				   .specification(specification)
				   .uom(uom)
				   .status(status)
				   .createdBy(createdBy)
				   .createdDate(createdDate)
				   .build();
	}
}
