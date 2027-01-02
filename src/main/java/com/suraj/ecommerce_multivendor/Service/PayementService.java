package com.suraj.ecommerce_multivendor.Service;

import java.util.Set;

import com.razorpay.RazorpayException;
import com.stripe.model.PaymentLink;
import com.suraj.ecommerce_multivendor.modal.Order;
import com.suraj.ecommerce_multivendor.modal.PayementOrder;
import com.suraj.ecommerce_multivendor.modal.User;

public interface PayementService {

	PayementOrder createOrder(User user , Set<Order> orders);
	PayementOrder getPayementOrderById(Long orderId) throws Exception;
	PayementOrder getPayementOrderByPayementId(String orderId) throws Exception;
	Boolean ProceedPayementOrder(PayementOrder payementOrder,
								 String payementId,
								 String payementLinkId) throws RazorpayException;
	PaymentLink createRazorpayPayementLink(User user , Long amount , Long orderId);
	
	String createStripePayementLink(User user , Long amount , Long orderId);
	
}
