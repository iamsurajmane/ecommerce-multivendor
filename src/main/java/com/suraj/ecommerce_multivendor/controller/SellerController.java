package com.suraj.ecommerce_multivendor.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.suraj.ecommerce_multivendor.Service.AuthService;
import com.suraj.ecommerce_multivendor.Service.SellerService;
import com.suraj.ecommerce_multivendor.request.LoginRequest;
import com.suraj.ecommerce_multivendor.response.AuthResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sellers")
public class SellerController {
	
	private final SellerService sellerService;
	private final AuthService authService;
	
	
	@PostMapping("/login")
	public ResponseEntity<AuthResponse> loginSeller(
			@RequestBody LoginRequest req) throws Exception{
		
		String otp = req.getOtp();
		String email = req.getEmail();
		
//		VerificationCode verificationCode = verificationCodeRepository.findByEmail(email);
//		
//		if(verificationCode == null || !verificationCode.getOtp().equals(req.getOtp())) {
//			throw new Exception("wrong otp...");
//		}
		
		req.setEmail("seller_"+email);
		AuthResponse authResponse = authService.signin(req);
		return ResponseEntity.ok(authResponse);
	}
}
