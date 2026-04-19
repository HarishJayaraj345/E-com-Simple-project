package com.store.ecommerce.ordermanagement.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.store.ecommerce.ordermanagement.dto.OrderRequestDto;
import com.store.ecommerce.ordermanagement.dto.OrderResponseDto;
import com.store.ecommerce.ordermanagement.mapper.OrderMapper;
import com.store.ecommerce.ordermanagement.model.Order;
import com.store.ecommerce.ordermanagement.repository.orderRepository;
import com.store.ecommerce.productmanagement.model.Product;
import com.store.ecommerce.productmanagement.repository.productRepository;
import com.store.ecommerce.usermanagement.model.User;
import com.store.ecommerce.usermanagement.repository.userRepository;

@Service
public class OrderService implements orderInterface{
	
	@Autowired
	private orderRepository orderRepo;
	
	@Autowired
	private userRepository userRepo;
	
	@Autowired
	private productRepository productRepo;

	@Override
	public Order getOrderById(int id) {
		Optional<Order> order =orderRepo.findById(id);
		order.orElseThrow(()->new RuntimeException("order id not found"));
		Order ord =order.get();
		return ord;
		
	}

	@Override
	public OrderResponseDto saveOrder(OrderRequestDto reqDto) {
		
		Order  order =	OrderMapper.toEnity(reqDto);
		
		// user
		User user=	userRepo.findById(reqDto.getUserId()).orElseThrow(()-> new RuntimeException("user not found"));
		order.setUser(user);
		// set products
		List<Product> products =productRepo.findAllById(reqDto.getProductIds());
		order.setProducts(products);
		// calculate total
		double total =products.stream().mapToDouble(Product::getProductPrice).sum();
		order.setTotalAmount(total);
		// date
		order.setOrderDate(LocalDateTime.now());
		
		Order saveOrder =orderRepo.save(order);
		
		return OrderMapper.toDto(saveOrder);
		
	}
	@Override
	public Page<OrderResponseDto> getAllOrders(Pageable page) {
		Page<Order> pages=orderRepo.findAll(page);
		return pages.map(OrderMapper::toDto);
		
	}

	

}
