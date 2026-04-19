package com.store.ecommerce.ordermanagement.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.store.ecommerce.productmanagement.dto.ProductResponseDto;
import com.store.ecommerce.usermanagement.dto.UserResponseDto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDto {

	private int orderId;
	private double totalAmount;
	private String status;
	private LocalDateTime orderDate;
	private String deliveryaddress;
	
   private UserResponseDto user;
	
	private List<ProductResponseDto> products;
}


//{
//	  "orderId": 1,
//	  "totalAmount": 27400.0,
//	  "status": "PLACED",
//	  "orderDate": "2026-03-31T12:30:00",
//	  "deliveryAddress": "Chennai",
//	  "user": {
//	    "userId": 1,
//	    "username": "arun",
//	    "email": "arun@gmail.com"
//	  },
//	  "products": [
//	    {
//	      "productId": 1,
//	      "productName": "Laptop",
//	      "productPrice": 25000,
//	      "categoryName": "Electronics"
//	    }
//	  ]
//	}
