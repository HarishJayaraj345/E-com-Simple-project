package com.store.ecommerce.usermanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.store.ecommerce.usermanagement.model.Address;

@Repository
public interface addressRepository extends JpaRepository<Address, Integer> {

}
