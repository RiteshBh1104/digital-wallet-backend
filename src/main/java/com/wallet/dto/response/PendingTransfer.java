package com.wallet.dto.response;

import java.math.BigDecimal;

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
public class PendingTransfer {
	private Long senderId;
	private Long receiverId;
	private Long senderWalletId;
	private Long receiverWalletId;
	private String otp;
	private BigDecimal amount;

}
