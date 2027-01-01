package com.suraj.ecommerce_multivendor.Service.impl;

import java.util.Set;

import org.springframework.stereotype.Service;

import com.stripe.model.PaymentLink;
import com.suraj.ecommerce_multivendor.Service.PayementService;
import com.suraj.ecommerce_multivendor.modal.Order;
import com.suraj.ecommerce_multivendor.modal.PayementOrder;
import com.suraj.ecommerce_multivendor.modal.User;
import com.suraj.ecommerce_multivendor.repository.OrderRepository;
import com.suraj.ecommerce_multivendor.repository.PayementOrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PayementServiceImpl implements PayementService{
	
	private final PayementOrderRepository payementOrderRepository;
	private final OrderRepository orderRepository;
	
	@Override
	public PayementOrder createOrder(User user, Set<Order> orders) {
		
		Long amount = orders.stream().mapToLong(Order::getTotalSellingPrice).sum();
		
		PayementOrder payementOrder = new PayementOrder();
		payementOrder.setAmount(amount);
		payementOrder.setUser(user);
		payementOrder.setOrders(orders);
		return payementOrderRepository.save(payementOrder);
	}

	@Override
	public PayementOrder getPayementOrderById(Long orderId) throws Exception {

		return payementOrderRepository.findById(orderId).orElseThrow(()->
				new Exception("payement order not found"));
	}

	@Override
	public PayementOrder getPayementOrderByPayementId(String orderId) throws Exception {

		PayementOrder payementOrder = payementOrderRepository.findByPayementLinkId(orderId);
		if(payementOrder == null) {
			throw new Exception("payement order not found with provided payement link if");
		}
		return payementOrder;
	}

	@Override
	public Boolean ProceedPayementOrder(PayementOrder payementOrder,
										String payementId, 
										String payementLinkId) {

		return null;
	}

	@Override
	public PaymentLink createRazorpayPayementLink(User user, Long amount, Long orderId) {

		return null;
	}

	@Override
	public String createStripePayementLink(User user, Long amount, Long orderId) {

		return null;
	}

}
