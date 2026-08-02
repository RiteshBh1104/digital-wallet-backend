package com.wallet.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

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
public class WalletResponse {
	private Long id;

	private BigDecimal balance;

	private BigDecimal dailyTransferLimit;

	private BigDecimal dailyTransferredAmount;

	private WalletStatus walletStatus;

	private LocalDateTime createdAt;
}
