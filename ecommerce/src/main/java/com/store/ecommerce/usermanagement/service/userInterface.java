package com.store.ecommerce.usermanagement.service;

import org.springframework.http.ResponseEntity;

import com.store.ecommerce.usermanagement.dto.UserRequestDto;
import com.store.ecommerce.usermanagement.dto.UserResponseDto;

public interface userInterface {

	UserResponseDto saveUser(UserRequestDto reqDto);

	ResponseEntity<UserResponseDto> getUserById(int id);

}
