package com.store.ecommerce.usermanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.store.ecommerce.usermanagement.dto.AddressRequestDto;
import com.store.ecommerce.usermanagement.dto.AddressResponseDto;
import com.store.ecommerce.usermanagement.mapper.AddressMapper;
import com.store.ecommerce.usermanagement.model.Address;
import com.store.ecommerce.usermanagement.repository.addressRepository;

@Service
public class AddressService implements addressInterface{
     
	@Autowired
	private addressRepository addressRepo;
	
	@Override
	public AddressResponseDto saveAddress(AddressRequestDto addressreqDto) {
		  
		Address userobj= addressRepo.findById(addressreqDto.getUserId()).orElseThrow();
		
		Address addobj = AddressMapper.toEnity(addressreqDto);
		addobj.setUser(userobj.getUser());
		addressRepo.save(addobj);
		return AddressMapper.toDto(addobj);
	}

}
