package com.wallet.dto.response;


import com.wallet.enums.AddressType;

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
public class AddressResponse {

	private Long id;

	private String city;

	private String state;

	private String country;

	private String pincode;

	private AddressType addressType;
}
