package com.wallet.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wallet.dto.request.UpdateUserRequest;
import com.wallet.dto.response.ApiResponse;
import com.wallet.dto.response.UserResponse.UserProfileResponse;
import com.wallet.dto.response.UserResponse.UserSummaryResponse;
import com.wallet.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
@EnableMethodSecurity
public class UserController {

	private final UserService userService;

    
    @GetMapping(value="/myProfile")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<UserProfileResponse>> myProfile()
    {
    	System.out.println("Request reach to controller");
    	UserProfileResponse profileResponse = userService.myProfile();
    	return ResponseEntity.ok(ApiResponse.responseCreated("Your Profile Info ", profileResponse));
    }
    
    
    @GetMapping("/getProfile/{phone}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<UserSummaryResponse>> getProfile(@PathVariable String phone)
    {
    	UserSummaryResponse userSummaryResponse =  userService.getProfile(phone);
    	return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.responseCreated("User Found", userSummaryResponse));
    }
    
    @PutMapping("/updateMyProfile")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<UserProfileResponse>> updateProfile(
    		@RequestBody @Valid UpdateUserRequest request
    		){
    	
    	UserProfileResponse response = userService.updateProfile(request);
    	
    	return ResponseEntity.ok(
    			ApiResponse.responseCreated(
    					"Profile updated successfully",
    					response
    					)
    			);
    }

    @DeleteMapping("/delete")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<Void>> deleteMyAccount() {

        userService.deleteMyAccount();

        return ResponseEntity.ok(
                ApiResponse.responseCreated(
                        "Account deleted successfully.",
                        null
                )
        );
    }
    
    
    @GetMapping("/getAllProfiles")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<UserSummaryResponse>>> getAllProfile(
    		@RequestParam(required = false, defaultValue = "0") int pageNo,
    		@RequestParam(required = false, defaultValue = "2") int pageSize,
    		@RequestParam(required = false, defaultValue = "id") String sortBy,
    		@RequestParam(required = false, defaultValue = "ASC") String sortDir,
    		@RequestParam(required = false) String search)
    {
    	List<UserSummaryResponse> userSummaryResponseList =  userService.getAllProfile(pageNo,pageSize,sortBy,sortDir,search);
    	return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.responseCreated("List of Users", userSummaryResponseList));
    }   
    
    @GetMapping("/test")
    public String test() {
        return "working";
    }
    
}