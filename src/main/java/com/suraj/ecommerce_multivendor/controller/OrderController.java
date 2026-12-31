package com.suraj.ecommerce_multivendor.controller;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.suraj.ecommerce_multivendor.Service.CartService;
import com.suraj.ecommerce_multivendor.Service.OrderService;
import com.suraj.ecommerce_multivendor.Service.SellerReportService;
import com.suraj.ecommerce_multivendor.Service.SellerService;
import com.suraj.ecommerce_multivendor.Service.UserService;
import com.suraj.ecommerce_multivendor.domain.PayementMethod;
import com.suraj.ecommerce_multivendor.modal.Address;
import com.suraj.ecommerce_multivendor.modal.Cart;
import com.suraj.ecommerce_multivendor.modal.Order;
import com.suraj.ecommerce_multivendor.modal.OrderItem;
import com.suraj.ecommerce_multivendor.modal.PayementOrder;
import com.suraj.ecommerce_multivendor.modal.Seller;
import com.suraj.ecommerce_multivendor.modal.SellerReport;
import com.suraj.ecommerce_multivendor.modal.User;
import com.suraj.ecommerce_multivendor.response.PayementLinkResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {

	private final OrderService orderService;
	private final UserService userService;
	private final CartService cartService;
	private final SellerService sellerService;
	private final SellerReportService sellerReportService;
	
//	private final SellerReportService sellerReportService;
	
	@PostMapping
	public ResponseEntity<PayementLinkResponse> createOrderHandler(
			@RequestBody Address shippingAddress,
			@RequestParam PayementMethod payementMethod,
			@RequestHeader("Authorization") String jwt) throws Exception{
		
		User user = userService.findUserByJwtToken(jwt);

		Cart cart = cartService.findUserCart(user);

		Set<Order> orders = orderService.createOrder(user, shippingAddress, cart);

//		PayementOrder payementOrder = payementService.createOrder(user, orders);

		PayementLinkResponse res = new PayementLinkResponse();
		
//		if (payementMethod.equals(PayementMethod.RAZORPAY)) {
//
//		    PayementLink payment = payementService.createRazorpayPaymentLink(
//		            user,
//		            payementOrder.getAmount(),
//		            payementOrder.getId()
//		    );
//
//		    String payementUrl = payement.get("short_url");
//		    String payementUrlId = payement.get("id");
//
//		    res.setPayement_link_url(payementUrl);
//
//		    payementOrder.setPayementLinkId(payementUrlId);
//		    payementOrderRepository.save(payementOrder);
//		}
//		else {
//		    String payementUrl = payementService.createStripePaymentLink(
//		            user,
//		            payementOrder.getAmount(),
//		            payementOrder.getId()
//		    );
//
//		    res.setPayement_link_url(payementUrl);
//		}

		return new ResponseEntity<>(res, HttpStatus.OK);
	}
	
	@GetMapping("/user")
	public ResponseEntity<List<Order>> usersOrderHistoryHandler(
	        @RequestHeader("Authorization") String jwt) throws Exception {

	    User user = userService.findUserByJwtToken(jwt);

	    List<Order> orders = orderService.userOrderHistroy(user.getId());

	    return new ResponseEntity<>(orders, HttpStatus.ACCEPTED);
	}

	@GetMapping("/{orderId}")
	public ResponseEntity<Order> getOrderById(
	        @PathVariable Long orderId,
	        @RequestHeader("Authorization") String jwt)
	        throws Exception {

	    User user = userService.findUserByJwtToken(jwt);

	    Order orders = orderService.findOrderById(orderId);

	    return new ResponseEntity<>(orders, HttpStatus.ACCEPTED);
	}
	
	@GetMapping("/item/{orderItemId}")
	public ResponseEntity<OrderItem> getOrderItemById(
	        @PathVariable Long orderItemId,
	        @RequestHeader("Authorization") String jwt) throws Exception {

	    System.out.println("----- controller ");

	    User user = userService.findUserByJwtToken(jwt);

	    OrderItem orderItem = orderService.getOrderItemById(orderItemId);

	    return new ResponseEntity<>(orderItem, HttpStatus.ACCEPTED);
	}
	
	@PutMapping("/{orderId}/cancel")
	public ResponseEntity<Order> cancelOrder(
	        @PathVariable Long orderId,
	        @RequestHeader("Authorization") String jwt
	) throws Exception {

	    User user = userService.findUserByJwtToken(jwt);

	    Order order = orderService.cancleOrder(orderId, user);

	    Seller seller = sellerService.getSellerById(order.getSellerId());
	    SellerReport report = sellerReportService.getSellerReport(seller);

	    report.setCancleOrders(report.getCancleOrders() + 1);
	    report.setTotalRefunds(report.getTotalRefunds() + order.getTotalSellingPrice());

	    sellerReportService.updateSellerReport(report);

	    return ResponseEntity.ok(order);
	}
}
