package com.wallet.entity;

import java.time.LocalDateTime;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.wallet.enums.Gender;
import com.wallet.enums.Role;
import com.wallet.enums.WalletStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;
	
	@NotBlank
    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

	@Email(message = "Invalid email")
	@NotBlank
	@Column(nullable = false, unique = true)
    private String email;
	
	@NotBlank
	@Pattern(
	    regexp = "^(\\+91|0)?[6-9]\\d{9}$",
	    message = "Invalid Indian phone number"
	)
	@Column(nullable = false, unique = true)
	private String phone;

    @NotBlank
    @Column(nullable = false, length = 255)
    private String password;

    @Enumerated(EnumType.STRING)
    @NotNull
    private Gender gender;
    
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Role role=Role.USER;
    
    @Builder.Default
    private Boolean enabled=true;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private WalletStatus walletStatus = WalletStatus.PENDING;
    
	@CreationTimestamp
	@Column(name = "created_at", updatable = false)
	private LocalDateTime createdAt;

	@UpdateTimestamp
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	@OneToOne(
		    mappedBy = "user",
		    cascade = CascadeType.ALL,
		    orphanRemoval = true,
		    fetch = FetchType.LAZY
		)
		private Wallet wallet;
	
	@OneToMany(mappedBy = "user", 
			cascade = CascadeType.ALL, 
			orphanRemoval = true, 
			fetch = FetchType.LAZY)
	@Builder.Default
	private List<Address> addresses = new ArrayList<>();
	
	@OneToOne(
		    mappedBy = "user",
		    cascade = CascadeType.ALL,
		    orphanRemoval = true,
		    fetch = FetchType.LAZY
		)
		private Kyc kyc;
}
