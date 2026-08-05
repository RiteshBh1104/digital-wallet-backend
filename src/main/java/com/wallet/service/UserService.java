package com.wallet.service;

import java.util.List;

import com.wallet.dto.request.UpdateUserRequest;
import com.wallet.dto.response.UserResponse.UserProfileResponse;
import com.wallet.dto.response.UserResponse.UserSummaryResponse;

public interface UserService {

	UserProfileResponse myProfile();

	UserSummaryResponse getProfile(String phone);

	void deleteMyAccount();

	UserProfileResponse updateProfile(UpdateUserRequest request);

	List<UserSummaryResponse> getAllProfile(int pageNo, int pageSize, String sortBy, String sortDir, String search);

}
