package com.suraj.ecommerce_multivendor.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.suraj.ecommerce_multivendor.Service.CartItemService;
import com.suraj.ecommerce_multivendor.Service.CartService;
import com.suraj.ecommerce_multivendor.Service.ProductService;
import com.suraj.ecommerce_multivendor.Service.UserService;
import com.suraj.ecommerce_multivendor.modal.Cart;
import com.suraj.ecommerce_multivendor.modal.CartItem;
import com.suraj.ecommerce_multivendor.modal.Product;
import com.suraj.ecommerce_multivendor.modal.User;
import com.suraj.ecommerce_multivendor.request.AddItemRequest;
import com.suraj.ecommerce_multivendor.response.ApiResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cart")
public class CartController {

	private final CartService cartService;
	private final CartItemService cartItemService;
	private final UserService userService;
	private final ProductService productService;
	
	@GetMapping
	public ResponseEntity<Cart> findUserCartHandler(
	        @RequestHeader("Authorization") String jwt) throws Exception{

	    User user = userService.findUserByJwtToken(jwt);

	    Cart cart = cartService.findUserCart(user);

	    return new ResponseEntity<Cart>(cart, HttpStatus.OK);
	}
	
	@PutMapping("/add")
	public ResponseEntity<CartItem> addItemToCart(
	        @RequestBody AddItemRequest req,
	        @RequestHeader("Authorization") String jwt) throws Exception {

	    User user = userService.findUserByJwtToken(jwt);

	    Product product = productService.findProductById(req.getProductId());

	    CartItem item = cartService.addCartItem(
	            user,
	            product,
	            req.getSize(),
	            req.getQuantity()
	    );

	    ApiResponse res = new ApiResponse();
	    res.setMessage("Item Added To Cart Successfully");

	    return new ResponseEntity<>(item, HttpStatus.ACCEPTED);
	}
	
	@DeleteMapping("/item/{cartItemId}")
	public ResponseEntity<ApiResponse> deleteCartItemHandler(
	        @PathVariable Long cartItemId,
	        @RequestHeader("Authorization") String jwt)
	        throws Exception {

	    User user = userService.findUserByJwtToken(jwt);

	    cartItemService.removeCartItem(user.getId(), cartItemId);

	    ApiResponse res = new ApiResponse();
	    res.setMessage("Item Remove From Cart");

	    return new ResponseEntity<ApiResponse>(res, HttpStatus.ACCEPTED);
	}
	
	@PutMapping("/item/{cartItemId}")
	public ResponseEntity<CartItem> updateCartItemHandler(
	        @PathVariable Long cartItemId,
	        @RequestBody CartItem cartItem,
	        @RequestHeader("Authorization") String jwt)
	        throws Exception {

	    User user = userService.findUserByJwtToken(jwt);

	    CartItem updatedCartItem = null;

	    if (cartItem.getQuantity() > 0) {
	        updatedCartItem = cartItemService.updateCartItem(
	                user.getId(),
	                cartItemId,
	                cartItem
	        );
	    }
	    
	    return new ResponseEntity<>(updatedCartItem,HttpStatus.ACCEPTED);
	}
}
