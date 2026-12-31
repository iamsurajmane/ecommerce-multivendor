package com.suraj.ecommerce_multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.ecommerce_multivendor.modal.SellerReport;

public interface SellerReportRepository extends JpaRepository<SellerReport , Long>{

	SellerReport findBySellerId(Long sellerId);
	
}
