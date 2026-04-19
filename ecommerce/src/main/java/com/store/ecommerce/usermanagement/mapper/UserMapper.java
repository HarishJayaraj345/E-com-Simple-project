package com.store.ecommerce.usermanagement.mapper;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;

import com.store.ecommerce.usermanagement.dto.UserRequestDto;
import com.store.ecommerce.usermanagement.dto.UserResponseDto;
import com.store.ecommerce.usermanagement.model.User;
import com.store.ecommerce.usermanagement.repository.userRepository;

public class UserMapper {

	// resquestDto to entity
	
	public static User toEntity(UserRequestDto reqDto) {
		
		User user = new User();
		
		user.setUsername(reqDto.getUsername());
		user.setEmail(reqDto.getEmail());
		user.setMobileNo(reqDto.getMobileNo());
		user.setCreatedAt(LocalDateTime.now());
		
		return user;
		
	}
	
	// entity to responseDto
	
	public static UserResponseDto toDto(User user) {
		
		UserResponseDto resDto = new UserResponseDto();
		
		resDto.setUsername(user.getUsername());
		resDto.setEmail(user.getEmail());
		resDto.setMobileNo(user.getMobileNo());
		resDto.setCreatedAt(user.getCreatedAt());
		
		
		return resDto;
	}

}
