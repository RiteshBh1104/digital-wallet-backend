package com.wallet.dto.request;

import java.math.BigDecimal;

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
	String receiverId;
	
	@Positive
	@NotNull
	BigDecimal amount;
	
	@Builder.Default
	String remarks = null;
	
}
