package com.suraj.ecommerce_multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.ecommerce_multivendor.modal.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem , Long>{

}
