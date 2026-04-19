package com.store.ecommerce.usermanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.store.ecommerce.usermanagement.dto.UserRequestDto;
import com.store.ecommerce.usermanagement.dto.UserResponseDto;
import com.store.ecommerce.usermanagement.service.userInterface;

@RestController
public class UserController {
	
	@Autowired
	private userInterface service;
	
	@PostMapping("/saveUser")
	public UserResponseDto saveUser(@RequestBody UserRequestDto reqDto) {
		return service.saveUser(reqDto);
	}
	
	@GetMapping("/getUserById/{id}")
	public ResponseEntity<UserResponseDto> getUserById(@PathVariable int id) {
		return service.getUserById(id);
		
	}
	

}
