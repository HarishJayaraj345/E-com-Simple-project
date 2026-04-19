package com.store.ecommerce.usermanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.store.ecommerce.usermanagement.model.User;

@Repository
public interface userRepository extends JpaRepository<User, Integer>{

}
