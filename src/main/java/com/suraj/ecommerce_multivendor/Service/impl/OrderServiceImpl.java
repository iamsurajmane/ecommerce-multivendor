package com.suraj.ecommerce_multivendor.Service.impl;

import java.util.ArrayList;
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
import com.suraj.ecommerce_multivendor.modal.OrderItem;
import com.suraj.ecommerce_multivendor.modal.User;
import com.suraj.ecommerce_multivendor.repository.AddressRepository;
import com.suraj.ecommerce_multivendor.repository.OrderItemRepository;
import com.suraj.ecommerce_multivendor.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService{

	private final OrderRepository orderRepository;
	private final AddressRepository addressRepository;
//	private final OrderStatus orderStatus;
	private final OrderItemRepository orderItemRepository;
	
	
	@Override
	public Set<Order> createOrder(User user, Address shippingAddress, Cart cart) {
		
		if(!user.getAddresses().contains(shippingAddress)) {
			user.getAddresses().add(shippingAddress);
		}
		
		Address address = addressRepository.save(shippingAddress);
		
		Map<Long,List<CartItem>> itemsBySeller = cart.getCartItems().stream()
				.collect(Collectors.groupingBy(item -> item.getProduct()
						.getSeller().getId()));
		
		Set<Order> orders = new HashSet<>();
		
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
		    createdOrder.setOrderStatus(OrderStatus.PENDING);
		    createdOrder.getPayementDetails().setStatus(PayementStatus.PENDING);
		    
		    Order savedOrder = orderRepository.save(createdOrder);
		    orders.add(savedOrder);
		    
		    List<OrderItem> orderItems = new ArrayList<>();
		    
		    for(CartItem item : items) {
		    	OrderItem orderItem = new OrderItem();
		    	orderItem.setOrder(savedOrder);
		    	orderItem.setMrpPrice(item.getMrpPrice());
		    	orderItem.setProduct(item.getProduct());
		    	orderItem.setQuantity(item.getQuantity());
		    	orderItem.setSize(item.getSize());
		    	orderItem.setUserId(item.getUserId());
		    	orderItem.setSellingPrice(item.getSellingPrice());
		    	
		        savedOrder.getOrderItem().add(orderItem);
		        
		        OrderItem savedOrderItem = orderItemRepository.save(orderItem);
		        orderItems.add(savedOrderItem);
		    }
		}
		return orders;
	}

	@Override
	public Order findOrderById(Long id) throws Exception {

		return orderRepository.findById(id).orElseThrow(()-> 
				new Exception("Order not found wiht this id - "+id));
	}

	@Override
	public List<Order> userOrderHistroy(Long userId) {
		
		return orderRepository.findByUserId(userId);
	}

	@Override
	public List<Order> sellersOrder(Long sellerId) {
		
		return orderRepository.findBySellerId(sellerId);
	}

	@Override
	public Order updateOrderStatus(Long orderId, OrderStatus orderStatus) throws Exception{
		Order order = findOrderById(orderId);
		order.setOrderStatus(orderStatus);
		return orderRepository.save(order);
	}


	@Override
	public Order cancleOrder(Long orderId, User user) throws Exception {
		Order order = findOrderById(orderId);
		
		if(user.getId().equals(order.getUser().getId())) {
			throw new Exception("You dont have access to this order..");
		}
		order.setOrderStatus(OrderStatus.CANCELLED);
		return orderRepository.save(order);
	}

	@Override
	public OrderItem getOrderItemById(Long id) throws Exception {
		
		return orderItemRepository.findById(id).orElseThrow(()->
				new Exception("order item not exist..."));
	}

	
}
