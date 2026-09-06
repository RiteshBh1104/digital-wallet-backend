package com.wallet.repository;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.wallet.entity.Wallet;

import jakarta.persistence.LockModeType;


@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long> {


	@Query("""
		    SELECT w
		    FROM Wallet w
		    JOIN w.user u
		    WHERE u.id = :userId
		      AND u.enabled = true
		      AND w.walletStatus = 'ACTIVE'
		""")
		Optional<Wallet> findByUserIdAndUserEnabledTrue(@Param("userId") Long userId);

	
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT w FROM Wallet w WHERE w.id = :walletId")
	Optional<Wallet> findByIdWithLock(@Param("walletId") Long walletId);

	@Modifying
    @Query("""
        UPDATE Wallet w 
        SET w.dailyTransferredAmount = 0,
            w.dailyTransferLimit = w.transferLimit,
            w.lastTransferAt = CURRENT_TIMESTAMP
        WHERE w.lastTransferAt < :startOfToday
    """)
    int resetDailyLimits(@Param("startOfToday") LocalDateTime startOfToday);
}
