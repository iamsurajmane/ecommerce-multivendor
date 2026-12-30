package com.suraj.ecommerce_multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.ecommerce_multivendor.modal.Cart;
import com.suraj.ecommerce_multivendor.modal.CartItem;
import com.suraj.ecommerce_multivendor.modal.Product;

public interface CartItemRepository extends JpaRepository<CartItem,Long>{

	CartItem findByCartAndProductAndSize(Cart cart,Product product,String size);
}
