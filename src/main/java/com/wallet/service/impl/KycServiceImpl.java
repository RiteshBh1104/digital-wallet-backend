package com.wallet.service.impl;

import java.time.LocalDateTime;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.wallet.config.CustomUserDetails;
import com.wallet.dto.request.KycRequest;
import com.wallet.dto.response.KycResponse;
import com.wallet.entity.Kyc;
import com.wallet.entity.User;
import com.wallet.entity.Wallet;
import com.wallet.enums.KycStatus;
import com.wallet.enums.WalletStatus;
import com.wallet.exception.BadRequestException;
import com.wallet.exception.ResourceNotFoundException;
import com.wallet.repository.KycRepository;
import com.wallet.repository.UserRepository;
import com.wallet.service.KycService;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class KycServiceImpl implements KycService {
	
	private final KycRepository kycRepository;
	private final UserRepository userRepository;
	

	@Override
	@Transactional
	public KycResponse kycVerification(@Valid KycRequest kycRequest) {

	    // Convert PAN to Uppercase
	    kycRequest.setPanCard(kycRequest.getPanCard().toUpperCase());

	    // Logged in user
	    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	    CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
	    User user = customUserDetails.getUser();

	    // Already verified
	    if (user.getKyc() != null
	            && user.getKyc().getKycStatus() == KycStatus.VERIFIED) {

	        throw new BadRequestException("KYC already completed.");
	    }

	    // Duplicate Aadhaar
	    if (kycRepository.existsByAadhaarCard(kycRequest.getAadhaarCard())) {
	        throw new BadRequestException("Aadhaar number already registered.");
	    }

	    // Duplicate PAN
	    if (kycRepository.existsByPanCard(kycRequest.getPanCard())) {
	        throw new BadRequestException("PAN number already registered.");
	    }

	    // Terms & Conditions
	    if (!Boolean.TRUE.equals(kycRequest.getAcceptedTerms())) {
	        throw new BadRequestException("Please accept terms and conditions.");
	    }

	    Kyc kyc = Kyc.builder()
	            .aadhaarCard(kycRequest.getAadhaarCard())
	            .panCard(kycRequest.getPanCard())
	            .kycStatus(KycStatus.VERIFIED)
	            .user(user)
	            .verifiedAt(LocalDateTime.now())
	            .build();

	    user.setKyc(kyc);
	    user.setWalletStatus(WalletStatus.ACTIVE);
	    Wallet wallet = user.getWallet();
	    wallet.setWalletStatus(WalletStatus.ACTIVE);

	   userRepository.save(user);

	    return KycResponse.builder()
	            .fullName(user.getFirstName() + " " + user.getLastName())
	            .email(user.getEmail())
	            .kycStatus(kyc.getKycStatus())
	            .walletStatus(wallet.getWalletStatus())
	            .build();
	}
	
	
	@Override
	public KycResponse getKycStatus() {

	    Authentication authentication =
	            SecurityContextHolder.getContext().getAuthentication();

	    CustomUserDetails customUserDetails =
	            (CustomUserDetails) authentication.getPrincipal();

	    User user = customUserDetails.getUser();

	    Kyc kyc = user.getKyc();

	    if (kyc == null) {
	        throw new ResourceNotFoundException("KYC not found.");
	    }

	    return KycResponse.builder()
	            .fullName(user.getFirstName() + " " + user.getLastName())
	            .email(user.getEmail())
	            .kycStatus(kyc.getKycStatus())
	            .walletStatus(user.getWallet().getWalletStatus())
	            .build();
	}

}
