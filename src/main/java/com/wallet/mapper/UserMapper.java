package com.wallet.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.wallet.dto.request.UserRequest.UserRegisterRequest;
import com.wallet.dto.response.UserResponse.UserProfileResponse;
import com.wallet.dto.response.UserResponse.UserSummaryResponse;
import com.wallet.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    @Mapping(target = "wallet", ignore = true)
	User toEntity(UserRegisterRequest userRegisterRequest);


	UserProfileResponse entityToProfileRepsonse(User userObject);


	UserSummaryResponse entityToProfileSummary(User user);



	List<UserSummaryResponse> userSummaryList(List<User> userList);

	
	
}
