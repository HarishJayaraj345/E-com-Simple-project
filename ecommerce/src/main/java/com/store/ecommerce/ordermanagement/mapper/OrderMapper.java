package com.store.ecommerce.ordermanagement.mapper;


import java.util.List;

import com.store.ecommerce.ordermanagement.dto.OrderRequestDto;
import com.store.ecommerce.ordermanagement.dto.OrderResponseDto;
import com.store.ecommerce.ordermanagement.model.Order;
import com.store.ecommerce.productmanagement.dto.ProductResponseDto;
import com.store.ecommerce.productmanagement.mapper.ProductMapper;
import com.store.ecommerce.usermanagement.dto.UserResponseDto;

public class OrderMapper {
	
	// requestDto to entity
	
	public static Order toEnity(OrderRequestDto resDto) {
		
		Order order = new Order();
		
		order.setStatus(resDto.getStatus());
		order.setDeliveryAddress(resDto.getDeliveryAddress());
		
		// user , products , totalamount , orderdate by service
		
		return order;
	}
	
	// entity to responseDto
	
	public static OrderResponseDto toDto(Order order) {
		
		OrderResponseDto resDto = new OrderResponseDto();
		resDto.setOrderId(order.getOrderId());		
		resDto.setTotalAmount(order.getTotalAmount());
		resDto.setStatus(order.getStatus());
		resDto.setOrderDate(order.getOrderDate());
		resDto.setDeliveryaddress(order.getDeliveryAddress());
		
		// user
		
		UserResponseDto userDto = new UserResponseDto();
		userDto.setUsername(order.getUser().getUsername());
		userDto.setEmail(order.getUser().getEmail());
		userDto.setMobileNo(order.getUser().getMobileNo());
		userDto.setCreatedAt(order.getUser().getCreatedAt());
		
		resDto.setUser(userDto);
		
		// products
		
		List<ProductResponseDto> productlist =order.getProducts().stream().map(ProductMapper::toDto).toList();		
		
		resDto.setProducts(productlist);
		
		return resDto;
	}

}
