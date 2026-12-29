package com.suraj.ecommerce_multivendor.Service;

import com.suraj.ecommerce_multivendor.modal.Cart;
import com.suraj.ecommerce_multivendor.modal.CartItem;
import com.suraj.ecommerce_multivendor.modal.Product;
import com.suraj.ecommerce_multivendor.modal.User;

public interface CartService {

	public CartItem addCartItem(
			User user,
			Product product,
			String size,
			int quantity
			);
	
	public Cart findUserCart(User user);
}
