package com.suraj.ecommerce_multivendor.modal;

import java.util.HashSet;
import java.util.Set;

import com.suraj.ecommerce_multivendor.domain.PayementMethod;
import com.suraj.ecommerce_multivendor.domain.PayementOrderStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
public class PayementOrder {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	private Long amount;
	
	private PayementOrderStatus payementOrderStatus = PayementOrderStatus.PENDING;
	
	private PayementMethod payementMethod;
	
	private String payementLinkId;
	
	@ManyToOne
	private User user;

	@OneToMany
	private Set<Order> orders = new HashSet<>();
}
