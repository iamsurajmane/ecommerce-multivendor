package com.suraj.ecommerce_multivendor.Service.impl;

import org.springframework.stereotype.Service;

import com.suraj.ecommerce_multivendor.Service.UserService;
import com.suraj.ecommerce_multivendor.config.JwtProvider;
import com.suraj.ecommerce_multivendor.modal.User;
import com.suraj.ecommerce_multivendor.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

	private final UserRepository userRepository;
	private final JwtProvider jwtProvider;
	
	@Override
	public User findUserByJwtToken(String jwt) throws Exception {
		
		String email = jwtProvider.getEmailFromJwtToken(jwt);
		
		User user = this.findUserByEmail(email);
		
		
		return user;
	}

	@Override
	public User findUserByEmail(String email) throws Exception {
		User user  = userRepository.findByEmail(email);
		
		if(user == null) {
			throw new Exception("User not found with email -"+email);
		}
		return user;
	}

	
}
