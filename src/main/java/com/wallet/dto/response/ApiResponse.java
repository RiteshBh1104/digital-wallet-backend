package com.wallet.dto.response;

import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {

	String message;
	T data;
	@Builder.Default
	LocalDateTime timeStamp = LocalDateTime.now();
	
	public static <T> ApiResponse<T> responseCreated(String message,T data){
		return ApiResponse.<T>builder()
		.message(message)
		.data(data)
		.build();
	}
	
}
