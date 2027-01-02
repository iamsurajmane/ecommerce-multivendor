package com.suraj.ecommerce_multivendor.Service.impl;

import java.util.Set;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.razorpay.Payment;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.suraj.ecommerce_multivendor.Service.PayementService;
import com.suraj.ecommerce_multivendor.domain.PayementOrderStatus;
import com.suraj.ecommerce_multivendor.domain.PayementStatus;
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
	
	@Value("${razorpay.api.key}")
	private String apiKey;

	@Value("${razorpay.api.secret}")
	private String apiSecret;
	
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
										String payementLinkId) throws RazorpayException {

		if(payementOrder.getPayementOrderStatus().equals(PayementOrderStatus.PENDING)) {
			RazorpayClient razorpay = new RazorpayClient(apiKey , apiSecret);
			
			Payment payement = razorpay.payments.fetch(payementId);
			
			String status = payement.get("status");
			if(status.equals("captured")) {
				Set<Order> orders = payementOrder.getOrders();
				for(Order order : orders) {
					order.setPayementStatus(PayementStatus.COMPLETED);
					orderRepository.save(order);
				}
				payementOrder.setPayementOrderStatus(PayementOrderStatus.SUCCESS);
				payementOrderRepository.save(payementOrder);
				return true;
			}
			payementOrder.setPayementOrderStatus(PayementOrderStatus.FAILED);
			payementOrderRepository.save(payementOrder);
			return false;
		}
		
		return false;
	}

	@Override
	public PaymentLink createRazorpayPayementLink(User user, Long amount, Long orderId) {
		amount = amount * 100;
		
		try {
			RazorpayClient razorpay = new RazorpayClient(apiKey , apiSecret);
			
			JSONObject payementLinkRequest  = new JSONObject();
			payementLinkRequest.put("amount", amount);
			payementLinkRequest.put("currency", "INR");
			
			JSONObject customer  = new JSONObject();
			customer.put("name", user.getFullName());
			customer.put("email",user.getEmail());
			payementLinkRequest.put("customer", customer);
			
			JSONObject notify  = new JSONObject();
			notify.put("email", true);
			payementLinkRequest.put("notify", notify);
			
			payementLinkRequest.put("callback_url",
					"https://localhost:3000/payement-success" + orderId);
			
			payementLinkRequest.put("callback_method", "get");
			
			PaymentLink paymentLink = razorpay.paymentLink.create(payementLinkRequest);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		return null;
	}

	@Override
	public String createStripePayementLink(User user, Long amount, Long orderId) {

		return null;
	}

}
