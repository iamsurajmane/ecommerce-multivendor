package com.suraj.ecommerce_multivendor.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.ecommerce_multivendor.domain.AccountStatus;
import com.suraj.ecommerce_multivendor.modal.Seller;

public interface SellerRepository extends JpaRepository<Seller,Long>{

	Seller findByEmail(String email);
	List<Seller> findByAccountStatus(AccountStatus accoundStatus);
}
