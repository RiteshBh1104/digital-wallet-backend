package com.wallet.dto.request;

import com.wallet.enums.WalletStatus;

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
public class AdminUserUpdateRequest {

    private Boolean enabled;

    private WalletStatus walletStatus;

}