package com.wallet.dto.response.UserResponse;

import com.wallet.enums.Gender;
import com.wallet.enums.KycStatus;
import com.wallet.enums.Role;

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
public class UserProfileResponse {
	private Long id;

	private String firstName;

	private String lastName;

	private String email;

	private String phone;

	private Gender gender;

	private Role role;

	private KycStatus kycStatus;

	private Boolean enabled;

}
