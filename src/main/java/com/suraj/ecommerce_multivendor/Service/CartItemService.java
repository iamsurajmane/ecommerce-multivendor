package com.suraj.ecommerce_multivendor.Service;

import com.suraj.ecommerce_multivendor.modal.CartItem;

public interface CartItemService {

	CartItem updateCartItem(Long userId , Long id , CartItem cartItem);
	void removeCartItem(Long userId , Long cartItemId);
	CartItem findCartItemById(Long id);
}
