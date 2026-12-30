package com.suraj.ecommerce_multivendor.Service;

import com.suraj.ecommerce_multivendor.modal.User;

public interface UserService {

	User findUserByJwtToken(String jwt) throws Exception;
	User findUserByEmail(String email) throws Exception;
	User findUserProfileByJwt(String jwt);
}
