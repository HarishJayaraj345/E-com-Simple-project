package com.store.ecommerce.usermanagement.service;

import com.store.ecommerce.usermanagement.dto.AddressRequestDto;
import com.store.ecommerce.usermanagement.dto.AddressResponseDto;

public interface addressInterface {

	AddressResponseDto saveAddress(AddressRequestDto addressreqDto);

}
