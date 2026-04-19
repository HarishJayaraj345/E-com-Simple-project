package com.store.ecommerce.productmanagement.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.store.ecommerce.productmanagement.dto.ProductRequestDto;
import com.store.ecommerce.productmanagement.dto.ProductResponseDto;
import com.store.ecommerce.productmanagement.mapper.ProductMapper;
import com.store.ecommerce.productmanagement.model.Category;
import com.store.ecommerce.productmanagement.model.Product;
import com.store.ecommerce.productmanagement.repository.categoryRepository;
import com.store.ecommerce.productmanagement.repository.productRepository;

@Service
public class ProductService implements productInterface {

	@Autowired
	private categoryRepository categoryRepo;
	
	@Autowired
	private productRepository productRepo;

	@Override
	public ProductResponseDto saveProduct(ProductRequestDto resDto) {
	    Category category = categoryRepo.findById(resDto.getCategoryId())
	            .orElseThrow(() -> new RuntimeException("Category not found"));

	    Product product = ProductMapper.toEntity(resDto);

	    product.setCategory(category);

	    productRepo.save(product);
	    
	    return ProductMapper.toDto(product);
	}

}
