package com.wallet.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.wallet.dto.response.ApiResponse;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse<Void>> handlerResourceNotFoundException(ResourceNotFoundException e) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.responseCreated(e.getMessage(), null));
	}

	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ApiResponse<Void>> handleBadRequestException(BadRequestException e) {

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.responseCreated(e.getMessage(), null));
	}

	@ExceptionHandler(DailyTransferLimitExceedException.class)
	public ResponseEntity<ApiResponse<Void>> handleDailyTransferLimitExceedException(DailyTransferLimitExceedException e) {

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.responseCreated(e.getMessage(), null));
	}

	@ExceptionHandler(InsufficientBalanceException.class)
	public ResponseEntity<ApiResponse<Void>> handleInsufficientBalanceException(InsufficientBalanceException e) {

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.responseCreated(e.getMessage(), null));
	}
}
