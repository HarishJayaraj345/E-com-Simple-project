package com.store.ecommerce.usermanagement.mapper;

import com.store.ecommerce.usermanagement.dto.AddressRequestDto;
import com.store.ecommerce.usermanagement.dto.AddressResponseDto;
import com.store.ecommerce.usermanagement.dto.UserResponseDto;
import com.store.ecommerce.usermanagement.model.Address;
public class AddressMapper {

	
	// requestDto to entity
	
	public static Address toEnity(AddressRequestDto reqDto) {
		
		Address address = new Address();
		
		address.setStreet(reqDto.getStreet());
		address.setCity(reqDto.getCity());
		address.setState(reqDto.getState());
		address.setPincode(reqDto.getPincode());
	
	    return address;
		
	}
	
	// entity to responseDto
	
	public static AddressResponseDto toDto(Address address) {
		
		AddressResponseDto resDto = new AddressResponseDto();
		
		resDto.setStreet(address.getStreet());
		resDto.setCity(address.getCity());
		resDto.setState(address.getState());
		resDto.setPincode(address.getPincode());
		
		UserResponseDto userDto = new UserResponseDto();
		
		userDto.setUsername(address.getUser().getUsername());
		userDto.setEmail(address.getUser().getEmail());
		userDto.setMobileNo(address.getUser().getMobileNo());
		userDto.setCreatedAt(address.getUser().getCreatedAt());
		
		resDto.setUser(userDto);
		
		return resDto;
		
	}

}
