package com.kh.stackFlow.item.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.stackFlow.auth.model.vo.CustomUserDetails;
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
		itemService.save(ird);
		return ResponseEntity.status(HttpStatus.CREATED).build();
		
	}
	@GetMapping
	public ResponseEntity<List<ItemResponseDto>> list(){
		itemService.list();
		return ResponseEntity.ok();
	}
	
}
