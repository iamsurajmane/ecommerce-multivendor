package com.suraj.ecommerce_multivendor.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.suraj.ecommerce_multivendor.Service.AuthService;
import com.suraj.ecommerce_multivendor.Service.EmailService;
import com.suraj.ecommerce_multivendor.Service.SellerReportService;
import com.suraj.ecommerce_multivendor.Service.SellerService;
import com.suraj.ecommerce_multivendor.config.JwtProvider;
import com.suraj.ecommerce_multivendor.domain.AccountStatus;
import com.suraj.ecommerce_multivendor.exceptions.SellerException;
import com.suraj.ecommerce_multivendor.modal.Seller;
import com.suraj.ecommerce_multivendor.modal.SellerReport;
import com.suraj.ecommerce_multivendor.modal.VerificationCode;
import com.suraj.ecommerce_multivendor.repository.VerificationCodeRepository;
import com.suraj.ecommerce_multivendor.request.LoginRequest;
import com.suraj.ecommerce_multivendor.response.AuthResponse;
import com.suraj.ecommerce_multivendor.utils.OtpUtil;

import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sellers")
public class SellerController {
	
	private final SellerService sellerService;
	private final AuthService authService;
	private final VerificationCodeRepository verificationCodeRepository;
	private final EmailService emailService;
	private final JwtProvider jwtProvider;
	private final SellerReportService sellerReportService;
	
	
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
	
	
	@PatchMapping("/verify/{otp}")
	public ResponseEntity<Seller> verifySellerEmail(
	        @PathVariable String otp) throws Exception {

	    VerificationCode verificationCode = verificationCodeRepository.findByOtp(otp);

	    if (verificationCode == null || !verificationCode.getOtp().equals(otp)) {
	        throw new Exception("wrong otp...");
	    }

	    Seller seller = sellerService.verifyEmail(verificationCode.getEmail(), otp);

	    return new ResponseEntity<>(seller, HttpStatus.OK);
	}
	
	
	@PostMapping
	public ResponseEntity<Seller> createSeller(
	        @RequestBody Seller seller) throws Exception, MessagingException {

	    Seller savedSeller = sellerService.createSeller(seller);

	    String otp = OtpUtil.generateOtp();
		
		VerificationCode verificationCode = new VerificationCode();
		verificationCode.setOtp(otp);
		verificationCode.setEmail(seller.getEmail());
		verificationCodeRepository.save(verificationCode);
	    
	    String subject = "S Bazaar Email Verification Code";
	    String text = "Welcome to S Bazaar, verify your account using this link ";
	    String frontend_url = "http://localhost:3000/verify-seller/";

	    emailService.sendVerificationOtpEmail(seller.getEmail(), verificationCode.getOtp(),subject,text + frontend_url);

	    return new ResponseEntity<>(savedSeller, HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Seller> getSellerById(@PathVariable Long id) throws SellerException{
		
		Seller seller = sellerService.getSellerById(id);
		return new ResponseEntity<>(seller,HttpStatus.OK);
	}
	
	@GetMapping("/profile")
	public ResponseEntity<Seller> getSellerByJwt(
	        @RequestHeader("Authorization") String jwt) throws Exception {

	    Seller seller = sellerService.getSellerProfile(jwt);

	    return new ResponseEntity<>(seller, HttpStatus.OK);
	}
	
	
	@GetMapping("/report")
	public ResponseEntity<SellerReport> getSellerReport(
	        @RequestHeader("Authorization") String jwt) throws Exception {

	    String email = jwtProvider.getEmailFromJwtToken(jwt);

	    Seller seller = sellerService.getSellerByEmail(email);

	    SellerReport report = sellerReportService.getSellerReport(seller);

	    return new ResponseEntity<>(report, HttpStatus.OK);
	}
	
	
	@GetMapping
	public ResponseEntity<List<Seller>> getAllSellers(
	        @RequestParam(required = false) AccountStatus status) {

	    List<Seller> sellers = sellerService.getAllSeller(status);

	    return ResponseEntity.ok(sellers);
	}

	@PatchMapping
	public ResponseEntity<Seller> updateSeller(
	        @RequestHeader("Authorization") String jwt,
	        @RequestBody Seller seller) throws Exception {

	    Seller profile = sellerService.getSellerProfile(jwt);

	    Seller updatedSeller = sellerService.updateSeller(profile.getId(), seller);

	    return ResponseEntity.ok(updatedSeller);
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteSeller(@PathVariable Long id) throws Exception{
		
		sellerService.deleteSeller(id);
		return ResponseEntity.noContent().build();
	}
}
