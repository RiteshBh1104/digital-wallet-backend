package com.wallet.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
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
public class KycRequest {

	@NotBlank
	@NotNull
	@Pattern(regexp = "^[2-9][0-9]{11}$", message = "Invalid Aadhaar number")
	private String aadhaarCard;

	@NotBlank(message = "PAN number is required")
	@NotNull
	@Pattern(regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$", message = "Invalid PAN number")
	private String panCard;

	@NotNull(message = "Please accept the terms and conditions")
	private Boolean acceptedTerms;
}
