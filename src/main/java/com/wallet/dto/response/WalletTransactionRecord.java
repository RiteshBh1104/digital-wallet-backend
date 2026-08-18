package com.wallet.dto.response;

import java.math.BigDecimal;

import java.time.LocalDateTime;

import com.wallet.enums.PaymentStatus;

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
public class WalletTransactionRecord {

    private PaymentStatus paymentStatus;

    private Long senderId;
    private String senderName;

    private Long receiverId;
    private String receiverName;

    private BigDecimal availableBalance;
    private LocalDateTime dateTime;
}
