package com.suraj.ecommerce_multivendor.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.ecommerce_multivendor.modal.Order;

public interface OrderRepository extends JpaRepository<Order,Long>{
	
	List<Order> findByUserId(Long userId);
	List<Order> findBySellerId(Long sellerId);
}
