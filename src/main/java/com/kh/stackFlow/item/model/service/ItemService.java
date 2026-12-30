package com.kh.stackFlow.item.model.service;

import org.springframework.stereotype.Service;

import com.kh.stackFlow.item.model.dao.ItemMapper;
import com.kh.stackFlow.item.model.dto.ItemRequestDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemService {

	private final ItemMapper itemMapper;
	
	public void save(ItemRequestDto ird) {
		
		
		itemMapper.save();
		//vo로 모양만들기
	}

}
