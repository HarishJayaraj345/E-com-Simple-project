package com.store.ecommerce.productmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.store.ecommerce.productmanagement.model.Category;

@Repository
public interface categoryRepository extends JpaRepository<Category, Integer> {

}
