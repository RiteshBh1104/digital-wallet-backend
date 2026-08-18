package com.wallet.service;

import com.wallet.dto.request.WalletAddMoney;
import com.wallet.dto.request.WalletSendMoney;
import com.wallet.dto.response.WalletProfileResponse;
import com.wallet.dto.response.WalletSummaryResponse;
import com.wallet.dto.response.WalletTransactionRecord;

public interface WalletService {

	WalletProfileResponse myWallet();
	
	WalletSummaryResponse checkBalance();

	WalletSummaryResponse addMoney(WalletAddMoney amount);

	String sendMoney(WalletSendMoney amount);
	
	WalletTransactionRecord verifyOtp(String Otp);
}
