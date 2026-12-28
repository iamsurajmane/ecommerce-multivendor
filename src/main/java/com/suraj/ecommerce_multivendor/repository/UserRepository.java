package com.suraj.ecommerce_multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.ecommerce_multivendor.modal.User;

public interface UserRepository extends JpaRepository<User,Long>{

	User findByEmail(String email);
}
