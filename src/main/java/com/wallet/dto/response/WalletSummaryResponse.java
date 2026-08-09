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
public class WalletSummaryResponse {

	private String userName;
	private String email;
	private Long walletId;
	private BigDecimal balance;
	
}
