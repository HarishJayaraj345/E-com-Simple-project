package com.store.ecommerce.productmanagement.mapper;

import org.springframework.beans.factory.annotation.Autowired;

import com.store.ecommerce.productmanagement.dto.CategoryRequestDto;
import com.store.ecommerce.productmanagement.dto.CategoryResponseDto;
import com.store.ecommerce.productmanagement.model.Category;
import com.store.ecommerce.productmanagement.repository.categoryRepository;

public class CategoryMapper {
	
	@Autowired
	private categoryRepository categoryRepo;

	// requestDto to entity

	public Category toEntity(CategoryRequestDto reqDto) {

		Category category = new Category();
		category.setCategoryName(reqDto.getCategoryName());

		return categoryRepo.save(category);
	}


	// entity to responseDto

	public CategoryResponseDto toDto(Category ct) {

		CategoryResponseDto resDto = new CategoryResponseDto();
		resDto.setCategoryName(ct.getCategoryName());

		return resDto;
	}



}
