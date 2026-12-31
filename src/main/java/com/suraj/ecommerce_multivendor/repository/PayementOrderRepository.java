package com.suraj.ecommerce_multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.ecommerce_multivendor.modal.PayementOrder;

public interface PayementOrderRepository extends JpaRepository<PayementOrder , Long>{
	
	PayementOrder findByPayementLinkId(String payementId);
}
