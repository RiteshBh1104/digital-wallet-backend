package com.wallet.service.impl;

import java.util.List;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.wallet.config.JwtService;
import com.wallet.dto.request.AddressRequest;
import com.wallet.dto.request.UserRequest.UserLoginRequest;
import com.wallet.dto.request.UserRequest.UserRegisterRequest;
import com.wallet.dto.response.LoginResponse;
import com.wallet.dto.response.LogoutResponse;
import com.wallet.dto.response.RegisterResponse;
import com.wallet.entity.Address;
import com.wallet.entity.User;
import com.wallet.entity.Wallet;
import com.wallet.enums.Role;
import com.wallet.exception.ResourceAlreadyExistException;
import com.wallet.mapper.AddressMapper;
import com.wallet.mapper.UserMapper;
import com.wallet.repository.UserRepository;
import com.wallet.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
@Validated
public class AuthServiceImpl implements AuthService {

	private final UserRepository userRepository;
	
	private final UserMapper userMapper;
	
	private final AddressMapper addressMapper;
	
	private final PasswordEncoder passwordEncoder;
	
	private final AuthenticationManager authenticationManager;
	
	private final JwtService jwtService;
	
	@Transactional
	@Override
	public RegisterResponse register(UserRegisterRequest userRegisterRequest) {
		
		if(userRepository.existsByEmailAndEnabledTrue(userRegisterRequest.getEmail()))
		{
			throw new ResourceAlreadyExistException("Email Id already exist...");
		}
		
		if(userRepository.existsByPhoneAndEnabledTrue(userRegisterRequest.getPhone()))
		{
			throw new ResourceAlreadyExistException("Phone Number already exist...");
		}
		
		User user = userMapper.toEntity(userRegisterRequest);
		user.setPassword(passwordEncoder.encode(userRegisterRequest.getPassword()));
		user.setRole(Role.USER);
		user.setEnabled(true);
		
		List<AddressRequest> addressRequestList =userRegisterRequest.getAddresses();
		
		List<Address> addressList = addressMapper.toAddressListEntity(addressRequestList);
		user.setAddresses(addressList);
		
		addressList.forEach(address -> address.setUser(user));
		
		Wallet wallet = Wallet.builder().user(user).build();
		user.setWallet(wallet);
		
		userRepository.save(user);
		
		return RegisterResponse
				.builder()
				.firstName(user.getFirstName())
				.email(user.getEmail())
				.role(user.getRole())
				.build();
	}

	@Override
	public LoginResponse login(@Valid UserLoginRequest userLoginRequest) {
		System.out.println("Login request in Service layer");
		
		UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(userLoginRequest.getEmail(), userLoginRequest.getPassword());
		
		Authentication authentication = authenticationManager.authenticate(authenticationToken);
		
		SecurityContextHolder.getContext().setAuthentication(authentication);
		
		String token = jwtService.generateToken(authentication);
		
		return LoginResponse.builder().accessToken(token).tokenType("Bearer").expiresIn(jwtService.getJwtExpiration()).build();
	}

	@Override
	public LogoutResponse logout() {

	    SecurityContextHolder.clearContext();

	    return LogoutResponse.builder()
	            .message("Logout successful")
	            .build();
	}

	
	
}
