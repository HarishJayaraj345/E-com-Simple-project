package com.store.ecommerce.ordermanagement.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.store.ecommerce.ordermanagement.dto.OrderRequestDto;
import com.store.ecommerce.ordermanagement.dto.OrderResponseDto;
import com.store.ecommerce.ordermanagement.model.Order;
import com.store.ecommerce.ordermanagement.service.orderInterface;

@RestController
public class OderController {
	
	@Autowired
	private orderInterface service;
	
	@GetMapping("/getOders/{id}")
	public Order getOrderById(@PathVariable int id) {
		return service.getOrderById(id);
	}
	
	@PostMapping("/saveOrder")
	public OrderResponseDto saveOrder(@RequestBody OrderRequestDto reqDto) {
		return service.saveOrder(reqDto);
	}
	
	@GetMapping("/getAllOrders")
	public Page<OrderResponseDto> getAllOrders(Pageable page) {
		return service.getAllOrders(page);
	}

}
