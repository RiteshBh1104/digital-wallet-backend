package com.wallet.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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
public class WalletSendMoney {
	
	@Positive
	Long receiverId;
	
	@Positive
	@NotNull
	BigDecimal amount;
	
	@Builder.Default
	String remarks = null;
	
	@NotBlank(message = "Please give Idempotency Key")
	private String idempotencyKey;
}

