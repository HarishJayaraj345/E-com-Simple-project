package com.store.ecommerce.ordermanagement.service;




import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.store.ecommerce.ordermanagement.dto.OrderRequestDto;
import com.store.ecommerce.ordermanagement.dto.OrderResponseDto;
import com.store.ecommerce.ordermanagement.model.Order;

public interface orderInterface {

	Order getOrderById(int id);

	OrderResponseDto saveOrder(OrderRequestDto reqDto);

    public Page<OrderResponseDto> getAllOrders(Pageable page);



}
