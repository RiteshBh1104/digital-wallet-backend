package com.wallet.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.wallet.enums.WalletStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "wallet")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Wallet {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@DecimalMin("0.00")
	@Builder.Default
	@Column(precision = 19, scale=2)
	private BigDecimal balance = new BigDecimal("0.0");
 
	@Builder.Default
	@Column(nullable = false)
	private BigDecimal dailyTransferLimit = new BigDecimal("10000.00");
	
	@Builder.Default
	@Column(nullable = false, precision = 19, scale = 2)
	private BigDecimal dailyTransferredAmount = BigDecimal.ZERO;

	@Builder.Default
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private WalletStatus walletStatus = WalletStatus.PENDING;

	@CreationTimestamp
	@Column(name="created_at", updatable = false)
	private LocalDateTime createdAt;
	
	@Column(name="last_transfer_at")
	private LocalDateTime lastTransferAt;
	
	@Column(name = "transfer_limit", nullable = false)
	@Builder.Default
	private BigDecimal transferLimit = new BigDecimal("10000.00");

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(
		    name = "user_id",
		    nullable = false,
		    unique = true
		)
	private User user;
	
	@OneToMany(mappedBy = "senderWallet")
	@Builder.Default
	private List<Transaction> sentTransactions = new ArrayList<>();;

	@OneToMany(mappedBy = "receiverWallet")
	@Builder.Default
	private List<Transaction> receivedTransactions = new ArrayList<>();;
}
