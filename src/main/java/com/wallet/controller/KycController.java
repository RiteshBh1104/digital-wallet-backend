package com.wallet.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wallet.dto.request.KycRequest;
import com.wallet.dto.response.ApiResponse;
import com.wallet.dto.response.KycResponse;
import com.wallet.service.KycService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/kyc")
@RequiredArgsConstructor
public class KycController {

	private final KycService kycService;

	@PostMapping("/verify")
	@PreAuthorize("isAuthenticated()")
	public ResponseEntity<ApiResponse<KycResponse>> kycVerification(@Valid @RequestBody KycRequest kycRequest) {
		System.out.println("Reached kyc controller");
		KycResponse reponse = kycService.kycVerification(kycRequest);
		return ResponseEntity.ok(ApiResponse.responseCreated("Kyc Done", reponse));
	}

	@GetMapping("/status")
	@PreAuthorize("isAuthenticated()")
	public ResponseEntity<ApiResponse<KycResponse>> getKycStatus() {
		KycResponse response = kycService.getKycStatus();
		return ResponseEntity.ok(ApiResponse.responseCreated("KYC Status", response));
	}

}
