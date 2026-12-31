package com.suraj.ecommerce_multivendor.Service;

import java.util.List;
import java.util.Set;

import com.suraj.ecommerce_multivendor.domain.OrderStatus;
import com.suraj.ecommerce_multivendor.modal.Address;
import com.suraj.ecommerce_multivendor.modal.Cart;
import com.suraj.ecommerce_multivendor.modal.Order;
import com.suraj.ecommerce_multivendor.modal.User;

public interface OrderService {

	Set<Order> createOrder(User user , Address shippingAddress , Cart cart);
	Order findOrderById(Long id);
	List<Order> userOrderHistroy(Long userId);
	List<Order> sellersOrder(Long sellerId);
	Order updateOrderStatus(Long orderId , OrderStatus orderStatus);
	Order cancleOrder(Long orderId , User user);
}
