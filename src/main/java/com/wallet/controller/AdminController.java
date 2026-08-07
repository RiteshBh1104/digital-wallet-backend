package com.wallet.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wallet.dto.request.AdminUserUpdateRequest;
import com.wallet.dto.response.ApiResponse;
import com.wallet.dto.response.UserResponse.UserProfileResponse;
import com.wallet.dto.response.UserResponse.UserSummaryResponse;
import com.wallet.service.AdminService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController()
@RequestMapping("/admin")
public class AdminController {

	private final AdminService adminService;
	
	@GetMapping("/getAllProfiles")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ApiResponse<List<UserSummaryResponse>>> getAllProfile(
			@RequestParam(required = false, defaultValue = "0") int pageNo,
			@RequestParam(required = false, defaultValue = "5") int pageSize,
			@RequestParam(required = false, defaultValue = "id") String sortBy,
			@RequestParam(required = false, defaultValue = "ASC") String sortDir,
			@RequestParam(required = false) String search) {
		List<UserSummaryResponse> userSummaryResponseList = adminService.getAllProfiles(pageNo, pageSize, sortBy,
				sortDir, search);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.responseCreated("List of Users", userSummaryResponseList));
	}
	

	@PreAuthorize("hasRole('ADMIN')")
	@PatchMapping("/update/{id}")
	public ResponseEntity<ApiResponse<UserProfileResponse>> updateUser(@Valid @PathVariable Long id,
			@RequestBody AdminUserUpdateRequest request) {

		if (request.getEnabled() == null && request.getWalletStatus() == null) {

			throw new IllegalArgumentException("Nothing to update");
		}

		UserProfileResponse response = adminService.updateUser(id, request);

		return ResponseEntity.ok(ApiResponse.responseCreated("User Updated Successfully ", response));
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/deleteUser/{id}")
	public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
		adminService.deleteUser(id);
		return ResponseEntity.ok(ApiResponse.responseCreated("User Deleted Successfully", null));
	}

}