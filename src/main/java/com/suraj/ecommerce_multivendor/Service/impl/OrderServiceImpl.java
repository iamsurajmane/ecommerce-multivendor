package com.suraj.ecommerce_multivendor.Service.impl;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.suraj.ecommerce_multivendor.Service.OrderService;
import com.suraj.ecommerce_multivendor.domain.OrderStatus;
import com.suraj.ecommerce_multivendor.domain.PayementStatus;
import com.suraj.ecommerce_multivendor.modal.Address;
import com.suraj.ecommerce_multivendor.modal.Cart;
import com.suraj.ecommerce_multivendor.modal.CartItem;
import com.suraj.ecommerce_multivendor.modal.Order;
import com.suraj.ecommerce_multivendor.modal.User;
import com.suraj.ecommerce_multivendor.repository.AddressRepository;
import com.suraj.ecommerce_multivendor.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService{

	private final OrderRepository orderRepository;
	private final AddressRepository addressRepository;
	private final OrderStatus orderStatus;
	
	
	@Override
	public Set<Order> createOrder(User user, Address shippingAddress, Cart cart) {
		
		if(!user.getAddresses().contains(shippingAddress)) {
			user.getAddresses().add(shippingAddress);
		}
		
		Address address = addressRepository.save(shippingAddress);
		
		Map<Long,List<CartItem>> itemsBySeller = cart.getCartItems().stream()
				.collect(Collectors.groupingBy(item -> item.getProduct()
						.getSeller().getId()));
		
		Set<Order> order = new HashSet<>();
		
		for (Map.Entry<Long, List<CartItem>> entry : itemsBySeller.entrySet()) {

		    Long sellerId = entry.getKey();
		    List<CartItem> items = entry.getValue();

		    int totalOrderPrice = items.stream()
		            .mapToInt(CartItem::getSellingPrice)
		            .sum();

		    int totalItem = items.stream()
		            .mapToInt(CartItem::getQuantity)
		            .sum();

		    Order createdOrder = new Order();
		    createdOrder.setUser(user);
		    createdOrder.setSellerId(sellerId);
		    createdOrder.setTotalmrpPrice(totalOrderPrice);
		    createdOrder.setTotalSellingPrice(totalOrderPrice);
		    createdOrder.setTotalItem(totalItem);
		    createdOrder.setShippingAddress(address);
		    createdOrder.setOrderStatus(orderStatus.PENDING);
		    createdOrder.getPayementDetails().setStatus(PayementStatus.PENDING);;
		}
		return null;
	}

	@Override
	public Order findOrderById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Order> userOrderHistroy(Long userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Order> sellersOrder(Long sellerId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Order updateOrderStatus(Long orderId, OrderStatus orderStatus) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Order cancleOrder(Long orderId, User user) {
		// TODO Auto-generated method stub
		return null;
	}

	
}
