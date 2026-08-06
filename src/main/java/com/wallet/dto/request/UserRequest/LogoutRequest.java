package com.wallet.dto.request.UserRequest;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogoutRequest {

    private String token;
}