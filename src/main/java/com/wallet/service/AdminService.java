package com.wallet.service;

import java.util.List;

import com.wallet.dto.request.AdminUserUpdateRequest;
import com.wallet.dto.response.UserResponse.UserProfileResponse;
import com.wallet.dto.response.UserResponse.UserSummaryResponse;

import jakarta.validation.Valid;

public interface AdminService {

	UserProfileResponse updateUser(Long id, AdminUserUpdateRequest request);

	List<UserSummaryResponse> getAllProfiles(int pageNo, int pageSize, String sortBy, String sortDir, String search);

	void deleteUser(Long id);
}
