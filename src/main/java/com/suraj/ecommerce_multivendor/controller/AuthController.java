package com.suraj.ecommerce_multivendor.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.suraj.ecommerce_multivendor.Service.AuthService;
import com.suraj.ecommerce_multivendor.domain.USER_ROLE;
import com.suraj.ecommerce_multivendor.modal.User;
import com.suraj.ecommerce_multivendor.modal.VerificationCode;
import com.suraj.ecommerce_multivendor.repository.UserRepository;
import com.suraj.ecommerce_multivendor.request.LoginOtpRequest;
import com.suraj.ecommerce_multivendor.request.LoginRequest;
import com.suraj.ecommerce_multivendor.response.ApiResponse;
import com.suraj.ecommerce_multivendor.response.AuthResponse;
import com.suraj.ecommerce_multivendor.response.SignUpRequest;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

	private final UserRepository userRepository;
	private final AuthService authService;
	@PostMapping("/signup")
	public ResponseEntity<AuthResponse> createUserHandler(@RequestBody SignUpRequest req) throws Exception{
		
		String jwt = authService.createUser(req);
		
		AuthResponse res = new AuthResponse();
		res.setJwt(jwt);
		res.setMessage("register success");
		res.setRole(USER_ROLE.ROLE_CUSTOMER);
		
		return ResponseEntity.ok(res);
	}
	
	
	
	@PostMapping("/sent/login-signup-otp")
	public ResponseEntity<ApiResponse> sentOtpHandler(
			@RequestBody LoginOtpRequest req) throws Exception{
		
		authService.sentLoginOtp(req.getEmail(),req.getRole());
		
		ApiResponse res = new ApiResponse();
		res.setMessage("Otp sent succesfully!!");
		
		return ResponseEntity.ok(res);
	}
	
	
	
	@PostMapping("/signing")
	public ResponseEntity<AuthResponse> loginHandler(@RequestBody LoginRequest req) throws Exception{
		
		AuthResponse authResponse = authService.signin(req);
		
		
		return ResponseEntity.ok(authResponse);
	}
}
