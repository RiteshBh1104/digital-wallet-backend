package com.wallet.service.impl;

import java.time.Duration;

import org.springframework.stereotype.Service;

import com.wallet.dto.response.PendingTransfer;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;

import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class RedisService {

    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper;

    public void setOtp(String userId, PendingTransfer pendingTransfers) {

        System.out.println(
            "Inside setOtp in Redis Service "
            + userId + " "
            + pendingTransfers.getOtp()
        );

        redisTemplate.opsForValue().set(
            userId,
            pendingTransfers,
            Duration.ofSeconds(60)
        );

        System.out.println("Otp saved ");
    }

    public PendingTransfer getOtp(String userId) {

        System.out.println("Inside getOtp in Redis Service " + userId);

        Object value = redisTemplate.opsForValue().get(userId);

        if (value == null) {
            return null;
        }

        PendingTransfer pendingTransfer =
                objectMapper.convertValue(
                        value,
                        PendingTransfer.class
                );

        System.out.println("returning " + pendingTransfer);

        return pendingTransfer;
    }

    public void deleteOtp(String userId) {

        redisTemplate.delete(userId);

        System.out.println("OTP DELETED from REDIS SERVICE");
    }
}