package com.wallet.service.impl;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.wallet.config.CustomUserDetails;
import com.wallet.dto.request.WalletAddMoney;
import com.wallet.dto.request.WalletSendMoney;
import com.wallet.dto.response.WalletProfileResponse;
import com.wallet.dto.response.WalletSummaryResponse;
import com.wallet.dto.response.WalletTransactionRecord;
import com.wallet.entity.Transaction;
import com.wallet.entity.User;
import com.wallet.entity.Wallet;
import com.wallet.enums.PaymentStatus;
import com.wallet.enums.TransactionStatus;
import com.wallet.enums.TransactionType;
import com.wallet.exception.BadRequestException;
import com.wallet.exception.DailyTransferLimitExceedException;
import com.wallet.exception.InsufficientBalanceException;
import com.wallet.exception.ResourceNotFoundException;
import com.wallet.repository.TransactionRepository;
import com.wallet.repository.UserRepository;
import com.wallet.repository.WalletRepository;
import com.wallet.service.WalletService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;



@Service
@Transactional
@RequiredArgsConstructor
public class WalletServiceImpl implements WalletService {

	private final WalletRepository walletRepository;

	private final UserRepository userRepository;
	
	private final TransactionRepository transactionRepository;

	private final User userDetail() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		CustomUserDetails customeUser = (CustomUserDetails) authentication.getPrincipal();
		return customeUser.getUser();
	}

	@Override
	public WalletProfileResponse myWallet() {
		User user = userDetail();
		Wallet wallet = walletRepository.findByUserIdAndUserEnabledTrue(user.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Wallet is not Activated Check Kyc once "));

		return WalletProfileResponse
				.builder()
				.balance(wallet.getBalance())
				.dailyTransferLimit(wallet.getDailyTransferLimit())
				.email(user.getEmail())
				.userName(user.getFirstName() + " " + user.getLastName())
				.walletId(wallet.getId())
				.dailyTransferredAmount(wallet.getDailyTransferredAmount())
				.build();
	}

	@Override
	public WalletSummaryResponse checkBalance() {

		User user = userDetail();

		Wallet wallet = walletRepository.findByUserIdAndUserEnabledTrue(user.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Wallet is not Activated Check Kyc once "));

		return WalletSummaryResponse.builder().balance(wallet.getBalance()).email(user.getEmail())
				.userName(user.getFirstName() + " " + user.getLastName()).walletId(wallet.getId()).build();
	}

	@Override
	public WalletSummaryResponse addMoney(WalletAddMoney amount) {
		User user = userDetail();

		Wallet wallet = walletRepository.findByUserIdAndUserEnabledTrue(user.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Wallet is not Activated Check Kyc once "));

		wallet.setBalance(wallet.getBalance().add(amount.getAmount()));

		return WalletSummaryResponse.builder().balance(wallet.getBalance()).email(user.getEmail())
				.userName(user.getFirstName() + " " + user.getLastName()).walletId(wallet.getId()).build();
	}

	@Override
	public WalletTransactionRecord sendMoney(WalletSendMoney request) {
		User sender = userDetail();

		User receiver = userRepository.findByIdAndEnabledTrue(request.getReceiverId())
				.orElseThrow(() -> new ResourceNotFoundException("Reciver not exist Check Id again "));

		Wallet senderWallet = walletRepository.findByUserIdAndUserEnabledTrue(sender.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Wallet is not Activated Check Kyc once "));

		Wallet receiverWallet = walletRepository.findByUserIdAndUserEnabledTrue(receiver.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Receiver Wallet is not Activated"));

		if(sender.getId()==receiver.getId()) {
			throw new BadRequestException("User Id and Reciever Id can't be same");
		}
		
		if (!(senderWallet.getDailyTransferLimit().compareTo(request.getAmount()) >= 0)) {
				throw new DailyTransferLimitExceedException("Your remaining daily transfer limit is "+senderWallet.getDailyTransferLimit());
		}

		if (!(senderWallet.getBalance().compareTo(request.getAmount()) >= 0)) {
				throw new InsufficientBalanceException("Sorry your current balance is "+senderWallet.getBalance());
		}

		senderWallet.setBalance(senderWallet.getBalance().subtract(request.getAmount()));

		senderWallet.setDailyTransferLimit(senderWallet.getDailyTransferLimit().subtract(request.getAmount()));
		
		senderWallet.setDailyTransferredAmount(senderWallet.getDailyTransferredAmount().add(request.getAmount()));
		
		senderWallet.setLastTransferAt(LocalDateTime.now());
		
		receiverWallet.setBalance(receiverWallet.getBalance().add(request.getAmount()));
		
		Transaction transaction = Transaction
		.builder()
		.amount(request.getAmount())
		.createdAt(LocalDateTime.now())
		.receiverWallet(receiverWallet)
		.senderWallet(senderWallet)
		.transactionStatus(TransactionStatus.SUCCESS)
		.transactionType(TransactionType.TRANSFER)
		.remarks(request.getRemarks())
		.referenceNumber("TXN-"+UUID.randomUUID().toString())
		.build();
			
		transactionRepository.save(transaction);
		
		return WalletTransactionRecord
				.builder()
				.availableBalance(senderWallet.getBalance())
				.dateTime(LocalDateTime.now())
				.paymentStatus(PaymentStatus.SUCCESSFULL)
				.receiverId(receiver.getId())
				.receiverName(receiver.getFirstName() + " " + receiver.getLastName())
				.senderId(sender.getId())
				.senderName(sender.getFirstName() + " " + sender.getLastName())
				.build();
	}
	
	
}
