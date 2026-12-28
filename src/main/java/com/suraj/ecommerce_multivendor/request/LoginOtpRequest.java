package com.suraj.ecommerce_multivendor.request;

import com.suraj.ecommerce_multivendor.domain.USER_ROLE;

import lombok.Data;

@Data
public class LoginOtpRequest {

	private String email;
	private String otp;
	private USER_ROLE role;
}
