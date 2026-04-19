package com.store.ecommerce.productmanagement.mapper;

import com.store.ecommerce.productmanagement.dto.ProductRequestDto;
import com.store.ecommerce.productmanagement.dto.ProductResponseDto;
import com.store.ecommerce.productmanagement.model.Category;
import com.store.ecommerce.productmanagement.model.Product;


public class ProductMapper {


	// requestDto to entity

	public static Product toEntity(ProductRequestDto reqdto) {

		Product product = new Product();

		product.setProductName(reqdto.getProductName());
		product.setProductPrice(reqdto.getProductPrice());
		// category  id add by service

		return product;
	}
	
	
	// entity to responseDto
	
	public static  ProductResponseDto toDto(Product product) {
		
		ProductResponseDto resDto = new ProductResponseDto();
		
		resDto.setProductName(product.getProductName());
		resDto.setProductPrice(product.getProductPrice());
		resDto.setCategoryName(product.getCategory().getCategoryName());
		
		return resDto;
		
	}
	
	   

}
