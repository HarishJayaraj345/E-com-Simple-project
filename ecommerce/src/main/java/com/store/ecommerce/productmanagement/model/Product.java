package com.store.ecommerce.productmanagement.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.store.ecommerce.ordermanagement.model.Order;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int productId;
	 
	@Column(name="product_name")
	private String productName;
	@Column(name="product_price")
	private Double productPrice;
	
	@JsonBackReference
	@ManyToMany(mappedBy = "products")
	private List<Order> orders;
	
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name ="category_id")
	private Category category;

}
