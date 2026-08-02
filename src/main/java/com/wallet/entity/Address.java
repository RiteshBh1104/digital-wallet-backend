package com.wallet.entity;

import com.wallet.enums.AddressType;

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
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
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
@Table(name="address")
public class Address {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	@Size(min = 2, max = 50)
	@NotBlank
	private String city;

	@Column(nullable = false)
	@Size(min = 2, max = 50)
	@NotBlank
	private String state;

	@Column(nullable = false)
	@Size(min = 2, max = 50)
	@NotBlank
	private String country;

	@NotBlank
	@Pattern(
	    regexp = "^[1-9][0-9]{5}$",
	    message = "Invalid pincode"
	)
	@Column(nullable = false, length = 6)
	private String pincode;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(name="address_type")
	private AddressType addressType;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	
}
