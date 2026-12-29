package com.suraj.ecommerce_multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.ecommerce_multivendor.modal.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem,Long>{

}
