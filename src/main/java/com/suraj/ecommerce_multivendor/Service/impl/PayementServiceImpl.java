package com.suraj.ecommerce_multivendor.Service.impl;

import java.util.Set;

import org.springframework.stereotype.Service;

import com.stripe.model.PaymentLink;
import com.suraj.ecommerce_multivendor.Service.PayementService;
import com.suraj.ecommerce_multivendor.modal.Order;
import com.suraj.ecommerce_multivendor.modal.PayementOrder;
import com.suraj.ecommerce_multivendor.modal.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PayementServiceImpl implements PayementService{@Override
	public PayementOrder createOrder(User user, Set<Order> orders) {
		
		return null;
	}

	@Override
	public PayementOrder getPayementOrderById(String orderId) {

		return null;
	}

	@Override
	public PayementOrder getPayementOrderByPayementId(String orderId) {

		return null;
	}

	@Override
	public Boolean ProceedPayementOrder(PayementOrder payementOrder, String payementId, String payementLinkId) {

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
