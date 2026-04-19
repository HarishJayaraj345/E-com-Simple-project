package com.store.ecommerce.ordermanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.store.ecommerce.ordermanagement.model.Order;

@Repository
public interface orderRepository extends JpaRepository<Order, Integer> {

}
