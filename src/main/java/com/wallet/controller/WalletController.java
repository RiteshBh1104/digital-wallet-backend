package com.wallet.controller;

import org.springframework.http.ResponseEntity;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wallet.dto.request.VerifyOtpRequest;
import com.wallet.dto.request.WalletAddMoney;
import com.wallet.dto.request.WalletSendMoney;
import com.wallet.dto.response.ApiResponse;
import com.wallet.dto.response.WalletProfileResponse;
import com.wallet.dto.response.WalletSummaryResponse;
import com.wallet.dto.response.WalletTransactionRecord;
import com.wallet.service.WalletService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/wallet")
@RequiredArgsConstructor
public class WalletController {

	private final WalletService walletService;

	@GetMapping("/myWallet")
	public ResponseEntity<ApiResponse<WalletProfileResponse>> myWallet() {

		WalletProfileResponse walletResponse = walletService.myWallet();

		return ResponseEntity.ok(ApiResponse.responseCreated("Wallet Details ", walletResponse));
	}

	@GetMapping("/checkBalance")
	public ResponseEntity<ApiResponse<WalletSummaryResponse>> checkBalance() {
		WalletSummaryResponse walletResponse = walletService.checkBalance();

		return ResponseEntity.ok(ApiResponse.responseCreated("Wallet Details ", walletResponse));
	}
	
	
	@PostMapping("/addMoney")
	public ResponseEntity<ApiResponse<WalletSummaryResponse>> addMoney(@Valid @RequestBody WalletAddMoney amount) {
		WalletSummaryResponse walletResponse = walletService.addMoney(amount);

		return ResponseEntity.ok(ApiResponse.responseCreated("Amount added successfully ", walletResponse));
	}
	
	
	@PostMapping("/sendMoney")
	public ResponseEntity<ApiResponse<String>> sendMoney(@Valid @RequestBody WalletSendMoney request) {
		String otp = walletService.sendMoney(request);

		return ResponseEntity.ok(ApiResponse.responseCreated("One Time Password ", otp));
	}

	
	@PostMapping("/verifyOtp")
	public ResponseEntity<ApiResponse<WalletTransactionRecord>> test(@RequestBody VerifyOtpRequest verifyOtpRequest) {
		WalletTransactionRecord walletResponse = walletService.verifyOtp(verifyOtpRequest.getOtp());

		return ResponseEntity.ok(ApiResponse.responseCreated("Amount deducted successfully ", walletResponse));
	}
}
