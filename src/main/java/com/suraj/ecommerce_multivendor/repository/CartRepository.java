package com.suraj.ecommerce_multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.ecommerce_multivendor.modal.Cart;

public interface CartRepository extends JpaRepository<Cart,Long>{

	Cart findByUserId(Long id);
}
