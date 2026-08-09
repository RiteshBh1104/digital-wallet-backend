package com.wallet.scheduler;

import java.time.LocalDateTime;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.wallet.repository.WalletRepository;

import lombok.RequiredArgsConstructor;

@Transactional
@Component
@RequiredArgsConstructor
public class WalletScheduler {

	private final WalletRepository walletRepository;

	@Scheduled(cron = "0 0 0 * * *")
	public void resetLimit() {

		LocalDateTime cutoff = LocalDateTime.now().minusHours(24);

		walletRepository.resetLimit(cutoff);

		System.out.println("Limit Reset");
	}

}
