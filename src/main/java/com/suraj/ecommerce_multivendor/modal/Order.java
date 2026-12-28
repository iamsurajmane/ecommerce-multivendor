package com.suraj.ecommerce_multivendor.modal;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.suraj.ecommerce_multivendor.domain.AccountStatus;
import com.suraj.ecommerce_multivendor.domain.OrderStatus;
import com.suraj.ecommerce_multivendor.domain.PayementStatus;
import com.suraj.ecommerce_multivendor.domain.USER_ROLE;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Table(name = "orders")
public class Order {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	private String orderId;
	
	@ManyToOne
	private User user;
	
	private Long sellerId;
	
	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL,orphanRemoval=true)
	private List<OrderItem> orderItem = new ArrayList<>();
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "shipping_address_id")
	private Address shippingAddress;
	
	@Embedded
	private PayementDetails payementDetails = new PayementDetails();
	
	private double totalmrpPrice;
	
	private Integer totalSellingPrice;
	
	private Integer discount;
	
	private OrderStatus orderStatus;
	
	private int totalItem;
	
	private PayementStatus payementStatus = PayementStatus.PENDING;
	
	private LocalDateTime orderDate = LocalDateTime.now();
	
	private LocalDateTime deliverDate = orderDate.plusDays(7);
}
