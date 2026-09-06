package com.wallet.service.impl;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.wallet.dto.response.PendingTransfer;
import com.wallet.exception.BadRequestException;
import com.wallet.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper;

    public String saveOtp(PendingTransfer pendingTransfer) {
        String otp = generateOtp();
        pendingTransfer.setOtp(otp);

        String key = "userId:" + pendingTransfer.getSenderId();

        redisTemplate.opsForValue().set(
                key,
                pendingTransfer,
                Duration.ofSeconds(60)
        );

        return otp;
    }

    public PendingTransfer checkOtp(String userId, String otp) {
        Object value = redisTemplate.opsForValue().get(userId);

        if (value == null) {
            throw new ResourceNotFoundException(
                    "OTP expired or transfer request not found"
            );
        }

        PendingTransfer pendingTransfer = objectMapper.convertValue(
                value,
                PendingTransfer.class
        );

        if (!pendingTransfer.getOtp().equals(otp)) {
            throw new BadRequestException("Invalid OTP");
        }

        return pendingTransfer;
    }

    public void deleteOtp(String userId) {
        redisTemplate.delete(userId);
    }

    private String generateOtp() {
        return String.valueOf(
                ThreadLocalRandom.current().nextInt(1000, 10000)
        );
    }

    public boolean checkAndSetIdempotency(Long userId, String idempotencyKey) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
        	throw new BadRequestException("Idempotency key is mandatory for this transaction");
        }

        String redisKey = "idempotency:" + userId + ":" + idempotencyKey;

        boolean isFirstRequest = redisTemplate.opsForValue().setIfAbsent(
                redisKey,
                "LOCKED",
                Duration.ofSeconds(10) 
        );

        return isFirstRequest;
    }
}