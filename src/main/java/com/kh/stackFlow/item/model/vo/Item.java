package com.kh.stackFlow.item.model.vo;

import java.sql.Date;

import com.kh.stackFlow.item.model.dto.ItemRequestDto;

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
	
	
	public static Item of(ItemRequestDto ird) {
		return Item.builder()
				   .itemCode(ird.getItemCode())
				   .itemName(ird.getItemName())
				   .specification(ird.getSpecification())
				   .uom(ird.getUom())
				   .build();
	}
}
