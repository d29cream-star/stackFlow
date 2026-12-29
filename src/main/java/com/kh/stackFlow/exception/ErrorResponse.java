package com.kh.stackFlow.exception;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Value;

@Value
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse<T> {

	private final Integer code;
	private final String msg;
	private final T data;
	
	public static <T> ErrorResponse<T> error(){
		return new ErrorResponse<>(400, "찾을 수 없습니다.", null);
	}
	
}
