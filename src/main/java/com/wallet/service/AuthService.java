package com.wallet.service;


import com.wallet.dto.request.UserRequest.UserLoginRequest;
import com.wallet.dto.request.UserRequest.UserRegisterRequest;
import com.wallet.dto.response.LoginResponse;
import com.wallet.dto.response.LogoutResponse;
import com.wallet.dto.response.RegisterResponse;

import jakarta.validation.Valid;


public interface AuthService {

	RegisterResponse register(UserRegisterRequest userRegisterRequest);

	LoginResponse login(@Valid UserLoginRequest userLoginRequest);
	
	LogoutResponse logout();

}
