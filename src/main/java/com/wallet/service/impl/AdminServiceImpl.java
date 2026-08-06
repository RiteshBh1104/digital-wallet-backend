package com.wallet.service.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.wallet.dto.request.AdminUserUpdateRequest;
import com.wallet.dto.response.UserResponse.UserProfileResponse;
import com.wallet.dto.response.UserResponse.UserSummaryResponse;
import com.wallet.entity.User;
import com.wallet.exception.ResourceNotFoundException;
import com.wallet.mapper.UserMapper;
import com.wallet.repository.AdminRepository;
import com.wallet.service.AdminService;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Transactional
@Validated
@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

	private final AdminRepository adminRepository;
	
	private final UserMapper userMapper;
	
	@Override
	public UserProfileResponse updateUser(Long id, AdminUserUpdateRequest request) {
		User user = null;;
		if(request.getEnabled()==null) {
			user = adminRepository.findByIdAndEnabledTrue(id).orElseThrow(
					()-> new ResourceNotFoundException(" User Not found ")
					);
		}
		else {
			user = adminRepository.findById(id).orElseThrow(
					()-> new ResourceNotFoundException(" User Not found ")
					);			
		}
		
		if(request.getEnabled()!=null) {
			user.setEnabled(request.getEnabled());
		}
		if(request.getWalletStatus()!=null) {
			user.setWalletStatus(request.getWalletStatus());
		}
		
		adminRepository.save(user);
		
		return userMapper.entityToProfileRepsonse(user);
		
	}

	
	@Override
	public void deleteUser(Long id) {
		User user = adminRepository.findByIdAndEnabledTrue(id).orElseThrow(
				()-> {
					if(adminRepository.existsById(id)) {
						throw new ResourceNotFoundException(" User is already deleted ");
					}
					throw new ResourceNotFoundException(" User Not found ");
				}
				);		
		user.setEnabled(false);
		
		adminRepository.save(user);
	}

	
	@Override
	public List<UserSummaryResponse> getAllProfiles(int pageNo,int pageSize,String sortBy,String sortDir,String search) {
		Sort sort = null;
		if(sortDir.equalsIgnoreCase("ASC")) {
			sort= Sort.by(sortBy).ascending();
		}
		else {
			sort = Sort.by(sortBy).descending();
		}
		Pageable pageable = PageRequest.of(pageNo, pageSize,sort);
		Page<User> page=null;
		if(search == null || search.isBlank()) {
			page = adminRepository.findByEnabledTrue(pageable);			
		}
		else {
//			page = userRepository.findByFirstName(search,pageable);
			page = adminRepository.searchUsers(search, pageable);
		}
		List<User> userList = page.getContent();
		
		List<UserSummaryResponse> userSummaryList =  userMapper.userSummaryList(userList);
		
		return userSummaryList;
	}

	
    
	
}
