package com.wallet.dto.response.UserResponse;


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
public class UserSummaryResponse {
	private Long id;

	private String firstName;

	private String lastName;

	private Role role;
}
