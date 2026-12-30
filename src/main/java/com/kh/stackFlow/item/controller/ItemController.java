package com.kh.stackFlow.item.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kh.stackFlow.item.model.dto.ItemCodeDto;
import com.kh.stackFlow.item.model.dto.ItemRequestDto;
import com.kh.stackFlow.item.model.dto.ItemResponseDto;
import com.kh.stackFlow.item.model.dto.UpdateItemDto;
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
	public ResponseEntity<List<ItemResponseDto>> findAll(@RequestParam(name="page", defaultValue="1") int page){
		return ResponseEntity.ok(itemService.findAll(page));
	}
	@PatchMapping
	public ResponseEntity<Void> updateByItemCode(@Valid @RequestBody UpdateItemDto uid){
		itemService.updateByItemCode(uid);
		return ResponseEntity.ok(null);
	}
	@DeleteMapping
	public ResponseEntity<Void> deleteByItemCode(@Valid @RequestBody ItemCodeDto ic){
		itemService.deleteByItemCode(ic);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
}
