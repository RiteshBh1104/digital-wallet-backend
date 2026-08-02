package com.wallet.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.wallet.enums.TransactionStatus;
import com.wallet.enums.TransactionType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
@Entity
@Table(name="transactions")
public class Transaction {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull
	private BigDecimal amount;

	@NotNull
	@Column(name="transaction_type")
	@Enumerated(EnumType.STRING)
	private TransactionType transactionType;

	@NotNull
	@Column(name="transaction_status")
	@Enumerated(EnumType.STRING)
	private TransactionStatus transactionStatus;

	@Column(name="reference_number",nullable=false, unique = true)
	private String referenceNumber;

	@Size(min = 2,max = 255)
	private String remarks;
	
	@CreationTimestamp
	@Column(name="created_at", updatable = false)
	private LocalDateTime createdAt;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "sender_wallet_id")
	private Wallet senderWallet;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "receiver_wallet_id")
	private Wallet receiverWallet;
}
