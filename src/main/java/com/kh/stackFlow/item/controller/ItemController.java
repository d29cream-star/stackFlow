package com.kh.stackFlow.item.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.stackFlow.item.model.dto.ItemRequestDto;
import com.kh.stackFlow.item.model.service.ItemService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/items")
@RequiredArgsConstructor
public class ItemController {

	private final ItemService itemService;
	
	@PostMapping
	public ResponseEntity<?> save(@Valid @RequestBody ItemRequestDto ird){
		return null;
		
	}
	
}
