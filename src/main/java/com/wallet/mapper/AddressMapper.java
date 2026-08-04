package com.wallet.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.wallet.dto.request.AddressRequest;
import com.wallet.entity.Address;

@Mapper(componentModel = "spring")
public interface AddressMapper {

	@Mapping(target ="id" , ignore = true)
	@Mapping(target ="user" , ignore = true)
	Address toAddressEntity(AddressRequest addressRequest);
	
	List<Address> toAddressListEntity(List<AddressRequest> addressRequest);
}
