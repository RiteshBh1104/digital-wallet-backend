package com.wallet.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WalletAddMoney {

	@Positive
	@NotNull
	private BigDecimal amount;
	
	@NotBlank(message = "Please give Idempotency Key")
	private String idempotencyKey;
	
}
