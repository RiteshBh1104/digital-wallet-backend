package com.wallet.controller;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wallet.dto.request.UserRequest.UserLoginRequest;
import com.wallet.dto.request.UserRequest.UserRegisterRequest;
import com.wallet.dto.response.ApiResponse;
import com.wallet.dto.response.LoginResponse;
import com.wallet.dto.response.LogoutResponse;
import com.wallet.dto.response.RegisterResponse;
import com.wallet.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthService authService;
	
	@PostMapping("/register")
	public ResponseEntity<ApiResponse<RegisterResponse>> register(@RequestBody @Valid UserRegisterRequest userRegisterRequest)
	{
		RegisterResponse authResponse = authService.register(userRegisterRequest);	
		String message = "User with name "+ authResponse.getFirstName()+" is created successfully ";
		ApiResponse<RegisterResponse> api =  ApiResponse.responseCreated(message, authResponse);
		return ResponseEntity.status(HttpStatusCode.valueOf(201)).body(api);
	}
		
	
	
	@PostMapping("/login")
	public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody UserLoginRequest userLoginRequest )
	{	
		System.out.println("Login request reached");
		LoginResponse loginResponse = authService.login(userLoginRequest);
		ApiResponse<LoginResponse> api = ApiResponse.responseCreated("User Found ", loginResponse);
		return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(api);
	}
	
	
	@PostMapping("/logout")
	public ResponseEntity<ApiResponse<LogoutResponse>> logout() {

	    LogoutResponse response = authService.logout();

	    ApiResponse<LogoutResponse> apiResponse =
	            ApiResponse.responseCreated(
	                    "User logged out successfully",
	                    response
	            );

	    return ResponseEntity.ok(apiResponse);
	}
	
}
