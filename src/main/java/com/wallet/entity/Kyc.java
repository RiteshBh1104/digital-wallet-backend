package com.wallet.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.wallet.enums.KycStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity()
@Table(name = "kyc")
public class Kyc {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "aadhaar_card", nullable = false, unique = true)
	@NotBlank(message = "Aadhaar number is required")
	@Pattern(
	        regexp = "^[2-9][0-9]{11}$",
	        message = "Invalid Aadhaar number"
	)
	private String aadhaarCard;

	@Column(name = "pan_card", nullable = false, unique = true)
	@NotBlank(message = "Pan Card number is required")
	@Pattern(
	        regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$",
	        message = "Invalid PAN card number"
	)
	private String panCard;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private KycStatus kycStatus = KycStatus.PENDING;
	
    @CreationTimestamp
    @Column(name = "submitted_at", updatable = false)
    private LocalDateTime submittedAt;
	
	@Column(name = "verified_at")
	private LocalDateTime verifiedAt;
	
	@Column(name = "rejection_reason")
	private String rejectionReason;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(
		    name = "user_id",
		    nullable = false,
		    unique = true
		)
	private User user;
}
