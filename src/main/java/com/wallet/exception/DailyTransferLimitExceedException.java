package com.wallet.exception;

public class DailyTransferLimitExceedException extends RuntimeException {
	
	public DailyTransferLimitExceedException(String message) {
		super(message);
	}
	
}
