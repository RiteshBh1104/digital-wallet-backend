package com.wallet.scheduler;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.wallet.repository.WalletRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class WalletScheduler {
    
    private final WalletRepository walletRepository;
    
    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void onStartup() {
        log.info("Checking limit reset on startup...");
        resetLimits();
    }
    
    @Scheduled(cron = "0 0 0 * * ?")
    @Transactional
    public void onMidnight() {
        log.info("Running scheduled limit reset...");
        resetLimits();
    }
    
    private void resetLimits() {
        LocalDateTime startOfToday = LocalDate.now().atStartOfDay();
        int updated = walletRepository.resetDailyLimits(startOfToday);
        log.info("Reset completed for {} wallets", updated);
    }
}