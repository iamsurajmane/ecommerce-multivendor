package com.suraj.ecommerce_multivendor.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.suraj.ecommerce_multivendor.Service.UserService;
import com.suraj.ecommerce_multivendor.modal.User;


import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class UserController {

	private final UserService userService;
	@GetMapping("/users/profile")
	public ResponseEntity<User> createUserHandler(
			@RequestHeader("Authorization") String jwt) 
						throws Exception{
		
		User user  = userService.findUserByJwtToken(jwt);
		
		return ResponseEntity.ok(user);
	}
	
}
