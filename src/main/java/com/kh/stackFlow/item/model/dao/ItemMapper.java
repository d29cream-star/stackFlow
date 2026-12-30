package com.kh.stackFlow.item.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.kh.stackFlow.item.model.dto.ItemCodeDto;
import com.kh.stackFlow.item.model.dto.ItemResponseDto;
import com.kh.stackFlow.item.model.dto.UpdateItemDto;
import com.kh.stackFlow.item.model.vo.Item;

@Mapper
public interface ItemMapper {

	int save(Item item);

	List<ItemResponseDto> findAll(@Param("offset") int offset, @Param("size") int size);

	int updateByItemCode(UpdateItemDto uid);

	int delteByItemCode(ItemCodeDto ic);

	
}
