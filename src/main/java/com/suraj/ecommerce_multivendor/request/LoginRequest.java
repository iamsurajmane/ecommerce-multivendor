package com.suraj.ecommerce_multivendor.request;

import lombok.Data;

@Data
public class LoginRequest {

	private String email;
	private String otp;
}
