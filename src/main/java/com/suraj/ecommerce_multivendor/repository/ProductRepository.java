package com.suraj.ecommerce_multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.ecommerce_multivendor.modal.Product;

public interface ProductRepository extends JpaRepository<Product,Long>{

}
