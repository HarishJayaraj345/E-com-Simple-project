package com.store.ecommerce.ordermanagement.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequestDto {
	
	private String status;
	private String deliveryAddress;
	private int userId;
	
	private List<Integer> productIds;
	
	

}

//{
//"status": "PLACED",
//"deliveryAddress": "Chennai",
//"userId": 1,
//"productIds": [1, 2]
//}
