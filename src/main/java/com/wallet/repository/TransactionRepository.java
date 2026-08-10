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
			CONCAT(sender.firstName, ' ', sender.lastName),
			sender.email,
			CONCAT(receiver.firstName, ' ', receiver.lastName),
			receiver.email,
			            t.amount,
			            t.createdAt,
			            t.referenceNumber
			        )
			        FROM Transaction t
			        JOIN t.senderWallet sw
			        JOIN sw.user sender
			        JOIN t.receiverWallet rw
			        JOIN rw.user receiver
			        WHERE sw.id = :walletId
			        """)
	Page<TransactionProfileResponse> findSendTransactions(@Param("walletId") Long walletId, Pageable pageable);

	@Query("""
			SELECT new com.wallet.dto.response.TransactionProfileResponse(
				CONCAT(sender.firstName, ' ', sender.lastName),
				sender.email,
				CONCAT(receiver.firstName, ' ', receiver.lastName),
				receiver.email,
			    t.amount,
			    t.createdAt,
			    t.referenceNumber
			)
			FROM Transaction t
			JOIN t.senderWallet sw
			JOIN sw.user sender
			JOIN t.receiverWallet rw
			JOIN rw.user receiver
			WHERE rw.id = :walletId
			""")
	Page<TransactionProfileResponse> findReceivedTransactions(@Param("walletId") Long walletId, Pageable pageable);

	@Query("""
			SELECT new com.wallet.dto.response.TransactionProfileResponse(
				CONCAT(sender.firstName, ' ', sender.lastName),
				sender.email,
				CONCAT(receiver.firstName, ' ', receiver.lastName),
				receiver.email,
			    t.amount,
			    t.createdAt,
			    t.referenceNumber
			)
			FROM Transaction t
			JOIN t.senderWallet sw
			JOIN sw.user sender
			JOIN t.receiverWallet rw
			JOIN rw.user receiver
			WHERE sw.id = :walletId
			   OR rw.id = :walletId
			""")
	Page<TransactionProfileResponse> findAllTransactions(@Param("walletId") Long walletId, Pageable pageable);

	@Query("""
			SELECT new com.wallet.dto.response.TransactionProfileResponse(
				CONCAT(sender.firstName, ' ', sender.lastName),
				sender.email,
				CONCAT(receiver.firstName, ' ', receiver.lastName),
				receiver.email,
			    t.amount,
			    t.createdAt,
			    t.referenceNumber
			)
			FROM Transaction t
			JOIN t.senderWallet sw
			JOIN sw.user sender
			JOIN t.receiverWallet rw
			JOIN rw.user receiver
			WHERE (sw.id = :myWalletId AND (receiver.email = :identifier OR receiver.phone = :identifier))
			   OR (rw.id = :myWalletId AND (sender.email = :identifier OR sender.phone = :identifier))
			""")
	Page<TransactionProfileResponse> findTransactionsWithUser(@Param("myWalletId") Long myWalletId,
			@Param("identifier") String identifier, Pageable pageable);
}