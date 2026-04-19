package com.store.ecommerce.productmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.store.ecommerce.productmanagement.dto.ProductRequestDto;
import com.store.ecommerce.productmanagement.dto.ProductResponseDto;
import com.store.ecommerce.productmanagement.service.productInterface;

@RestController
public class ProductController {
	
	@Autowired
	private productInterface service;
	
	@PostMapping("/saveProduct")
	public ProductResponseDto saveProduct(@RequestBody ProductRequestDto resDto) {
		return service.saveProduct(resDto);
	}

}
