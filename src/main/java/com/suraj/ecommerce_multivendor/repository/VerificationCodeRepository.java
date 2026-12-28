package com.suraj.ecommerce_multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraj.ecommerce_multivendor.modal.VerificationCode;

public interface VerificationCodeRepository extends JpaRepository<VerificationCode,Long>{

	VerificationCode findByEmail(String email);
	VerificationCode findByOtp(String otp);
}
