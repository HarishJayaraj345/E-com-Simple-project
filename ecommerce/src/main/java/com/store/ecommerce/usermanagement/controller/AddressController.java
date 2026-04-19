package com.store.ecommerce.usermanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.store.ecommerce.usermanagement.dto.AddressRequestDto;
import com.store.ecommerce.usermanagement.dto.AddressResponseDto;
import com.store.ecommerce.usermanagement.service.addressInterface;

@RestController
public class AddressController {
	
	@Autowired
	private addressInterface service;
	
	@PostMapping("/saveAddress")
	public AddressResponseDto saveAddress(@RequestBody AddressRequestDto addressreqDto) {
		return service.saveAddress(addressreqDto);
	}
	
	

}
