package com.wallet.service.impl;

import java.util.concurrent.ThreadLocalRandom;

import org.springframework.stereotype.Service;

import com.wallet.dto.response.PendingTransfer;
import com.wallet.exception.BadRequestException;
import com.wallet.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OtpService {
	
	private final RedisService redisService;
	
	public String saveOtp(PendingTransfer pendingTransfer) {
		System.out.println("Inside saveOtp in Otp Service "+pendingTransfer.getSenderId());
		 String otp = generateOtp();

	        pendingTransfer.setOtp(otp);

	        redisService.setOtp(
	                "userId:" + pendingTransfer.getSenderId(),
	                pendingTransfer
	        );

	        return otp;
		}
	
	
	public PendingTransfer checkOtp(String userId, String otp) {
		System.out.println("Inside checkOtp in Otp Service "+userId+" "+otp);

		 PendingTransfer pendingTransfer =
	                redisService.getOtp(userId);

	        if (pendingTransfer == null) {
	            throw new ResourceNotFoundException(
	                    "OTP expired or transfer request not found"
	            );
	        }

	        if (!pendingTransfer.getOtp().equals(otp)) {
	            throw new BadRequestException("Invalid OTP");
	        }

	        return pendingTransfer;
	}
	
	public void deleteOtp(String userId) {
        redisService.deleteOtp(userId);
    }

    private String generateOtp() {
        return String.valueOf(
                ThreadLocalRandom.current().nextInt(1000, 10000)
        );
    }
}
