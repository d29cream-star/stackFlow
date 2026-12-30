package com.kh.stackFlow.item.model.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kh.stackFlow.exception.FailInsertException;
import com.kh.stackFlow.exception.FailUpdateException;
import com.kh.stackFlow.item.model.dao.ItemMapper;
import com.kh.stackFlow.item.model.dto.ItemCodeDto;
import com.kh.stackFlow.item.model.dto.ItemRequestDto;
import com.kh.stackFlow.item.model.dto.ItemResponseDto;
import com.kh.stackFlow.item.model.dto.UpdateItemDto;
import com.kh.stackFlow.item.model.vo.Item;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemService {

	private final ItemMapper itemMapper;
	
	@Transactional
	public void save(ItemRequestDto ird) {
		Item item = Item.of(ird);
		int result = itemMapper.save(item);
		if(result < 1) {
			throw new FailInsertException("등록에 실패했습니다.");
		}
	}

	public List<ItemResponseDto> findAll(int page) {
		return itemMapper.findAll(page*20, 20);
	}
	@Transactional
	public void updateByItemCode(UpdateItemDto uid) {
		int result = itemMapper.updateByItemCode(uid);
		if(result < 1) {
			throw new FailUpdateException("수정에 실패했습니다.");
		}
	}

	@Transactional
	public void deleteByItemCode(ItemCodeDto ic) {
		int result = itemMapper.delteByItemCode(ic);
		if(result < 1) {
			throw new FailUpdateException("수정에 실패했습니다.");
		}		
	}

}
