package com.wallet.dto.response;

import com.wallet.enums.KycStatus;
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
public class KycResponse {

	String fullName;
	
	String email;
	
	KycStatus kycStatus;
	
	WalletStatus walletStatus;
}
