package com.wallet.service;

import com.wallet.dto.request.KycRequest;
import com.wallet.dto.response.KycResponse;

import jakarta.validation.Valid;

public interface KycService {

	KycResponse kycVerification(@Valid KycRequest kycRequest);
	
	KycResponse getKycStatus();

}
