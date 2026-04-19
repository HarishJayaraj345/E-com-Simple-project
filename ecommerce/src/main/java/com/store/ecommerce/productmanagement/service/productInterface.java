package com.store.ecommerce.productmanagement.service;

import com.store.ecommerce.productmanagement.dto.ProductRequestDto;
import com.store.ecommerce.productmanagement.dto.ProductResponseDto;


public interface productInterface {

	ProductResponseDto saveProduct(ProductRequestDto resDto);

}
