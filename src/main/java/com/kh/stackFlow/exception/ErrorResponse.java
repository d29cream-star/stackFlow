package com.kh.stackFlow.exception;

import org.springframework.http.ResponseEntity;

public class ErrorResponse<T> {

	private final Integer code;
	private final String msg;
	private final T data;
	
	public static <T> ErrorResponse<T> notFound(){
		return new ErrorResponse<T>(400, "찾을 수 없습니다.", null);
	}
	
}
