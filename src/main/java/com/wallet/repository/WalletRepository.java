package com.wallet.repository;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.wallet.entity.Wallet;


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

	@Modifying
	@Query("""
	    UPDATE Wallet w
	    SET w.dailyTransferLimit = 10000,
	        w.dailyTransferredAmount = 0
	    WHERE w.lastTransferAt <= :cutoff
	""")
	void resetLimit(@Param("cutoff") LocalDateTime cutoff);
}
