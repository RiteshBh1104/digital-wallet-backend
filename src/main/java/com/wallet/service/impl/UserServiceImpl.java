package com.wallet.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.wallet.config.CustomUserDetails;
import com.wallet.dto.request.UpdateUserRequest;
import com.wallet.dto.response.UserResponse.UserProfileResponse;
import com.wallet.dto.response.UserResponse.UserSummaryResponse;
import com.wallet.entity.User;
import com.wallet.entity.Wallet;
import com.wallet.exception.BadRequestException;
import com.wallet.exception.ResourceAlreadyExistException;
import com.wallet.exception.ResourceNotFoundException;
import com.wallet.mapper.UserMapper;
import com.wallet.repository.UserRepository;
import com.wallet.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

	private final UserRepository userRepository ;
	
	private final UserMapper userMapper;
	
	private User getCurrentUser() {

	    Authentication authentication =
	            SecurityContextHolder.getContext().getAuthentication();

	    CustomUserDetails customUserDetails =
	            (CustomUserDetails) authentication.getPrincipal();

	    return customUserDetails.getUser();
	}
	
	@Override
	public UserProfileResponse myProfile() {
		
		User user = getCurrentUser();
		return	userMapper.entityToProfileRepsonse(user);
	}

	@Override
	public UserSummaryResponse getProfile(String phone) {
		
		User user = userRepository.findByPhoneAndEnabledTrue(phone)
				 .orElseThrow(
						 		() ->new ResourceNotFoundException("User not found")
						 	 );
		
		UserSummaryResponse userSummaryResponse = userMapper.entityToProfileSummary(user);
		 
		return userSummaryResponse;
	}

	@Override
	public List<UserSummaryResponse> getAllProfile(int pageNo,int pageSize,String sortBy,String sortDir,String search) {
		Sort sort = null;
		if(sortDir.equalsIgnoreCase("ASC")) {
			sort= Sort.by(sortBy).ascending();
		}
		else {
			sort = Sort.by(sortBy).descending();
		}
		Pageable pageable = PageRequest.of(pageNo, pageSize,sort);
		Page<User> page=null;
		if(search==null) {
			page = userRepository.findByEnabledTrue(pageable);			
		}
		else {
//			page = userRepository.findByFirstName(search,pageable);
			page = userRepository.searchUsers(search, pageable);
		}
		List<User> userList = page.getContent();
		
		List<UserSummaryResponse> userSummaryList =  userMapper.userSummaryList(userList);
		
		return userSummaryList;
	}
	
	@Override
	public void deleteMyAccount() {

	    User user = getCurrentUser();

	    Wallet wallet = user.getWallet();

	    if (wallet != null &&
	        wallet.getBalance().compareTo(BigDecimal.ZERO) > 0) {

	        throw new BadRequestException(
	                "Wallet balance must be zero before deleting the account."
	        );
	    }

	    user.setEnabled(false);

	    userRepository.save(user);
	}
	
	@Override
	public UserProfileResponse updateProfile(UpdateUserRequest request) {


	    User user = getCurrentUser();


	    if(!user.getEmail().equals(request.getEmail())
	            && userRepository.existsByEmailAndEnabledTrue(request.getEmail())){

	        throw new ResourceAlreadyExistException(
	                "Email already exists"
	        );
	    }


	    if(!user.getPhone().equals(request.getPhone())
	            && userRepository.existsByPhoneAndEnabledTrue(request.getPhone())){

	        throw new ResourceAlreadyExistException(
	                "Phone number already exists"
	        );
	    }


	    user.setFirstName(request.getFirstName());

	    user.setLastName(request.getLastName());

	    user.setEmail(request.getEmail());

	    user.setPhone(request.getPhone());

	    user.setGender(request.getGender());


	    User updatedUser = userRepository.save(user);


	    return userMapper.entityToProfileRepsonse(updatedUser);

	}

}
