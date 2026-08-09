package com.wallet.dto.response;

import java.math.BigDecimal;

import com.wallet.enums.WalletStatus;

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
public class WalletProfileResponse {
	
	private String userName;
	private String email;
	private Long walletId;
	private BigDecimal balance;
	private BigDecimal dailyTransferLimit;
	private BigDecimal dailyTransferredAmount;
	private WalletStatus walletStatus;
}
