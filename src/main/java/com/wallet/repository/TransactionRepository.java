package com.wallet.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.wallet.dto.response.TransactionProfileResponse;
import com.wallet.entity.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

	@Query("""
			    SELECT new com.wallet.dto.response.TransactionProfileResponse(
			        u.firstName,
			        u.lastName,
			        u.email,
			        t.amount,
			        t.createdAt,
			        t.referenceNumber
			    )
			    FROM Transaction t
			    JOIN t.receiverWallet w
			    JOIN w.user u
			    WHERE t.senderWallet.id = :walletId
			""")
	Page<TransactionProfileResponse> findSendTransactions(@Param("walletId") Long walletId, Pageable pageable);
}
