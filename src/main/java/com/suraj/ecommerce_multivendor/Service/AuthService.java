package com.suraj.ecommerce_multivendor.Service;

import com.suraj.ecommerce_multivendor.domain.USER_ROLE;
import com.suraj.ecommerce_multivendor.request.LoginRequest;
import com.suraj.ecommerce_multivendor.response.AuthResponse;
import com.suraj.ecommerce_multivendor.response.SignUpRequest;

public interface AuthService {

	void sentLoginOtp(String email , USER_ROLE role) throws Exception;
	String createUser(SignUpRequest req) throws Exception;
	AuthResponse signin(LoginRequest req) throws Exception;
}
