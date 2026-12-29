package com.suraj.ecommerce_multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.ecommerce_multivendor.modal.Category;

public interface CategoryRepository extends JpaRepository<Category , Long>{

	Category findByCategoryId(String categoryId);
}
