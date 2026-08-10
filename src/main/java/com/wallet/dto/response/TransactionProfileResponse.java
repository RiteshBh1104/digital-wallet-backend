package com.wallet.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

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
public class TransactionProfileResponse {

	private String senderName;
	private String senderEmail;

	private String receiverName;
	private String receiverEmail;

	private BigDecimal amount;
	private LocalDateTime createdAt;
	private String referenceNumber;
}