package com.store.ecommerce.ordermanagement.model;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.store.ecommerce.productmanagement.model.Product;
import com.store.ecommerce.usermanagement.model.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="orders")
public class Order {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int orderId;
	
	@Column(name = "total_amount")
	private double totalAmount;
	private String status;
	@Column(name = "order_date")
	private LocalDateTime orderDate;
	@Column(name = "delivery_address")
	private String deliveryAddress;
	
	@ManyToOne
	@JoinColumn(name="user_id")
	private User user;
	
	@JsonManagedReference
	@ManyToMany
	@JoinTable(
			name ="order_product",
			joinColumns = @JoinColumn(name="order_id"),
			inverseJoinColumns = @JoinColumn(name="product_id")
			)
	private List<Product> products;
	
}
