package com.suraj.ecommerce_multivendor.Service.impl;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.suraj.ecommerce_multivendor.Service.SellerService;
import com.suraj.ecommerce_multivendor.config.JwtProvider;
import com.suraj.ecommerce_multivendor.domain.AccountStatus;
import com.suraj.ecommerce_multivendor.domain.USER_ROLE;
import com.suraj.ecommerce_multivendor.exceptions.SellerException;
import com.suraj.ecommerce_multivendor.modal.Address;
import com.suraj.ecommerce_multivendor.modal.Seller;
import com.suraj.ecommerce_multivendor.repository.AddressRepository;
import com.suraj.ecommerce_multivendor.repository.SellerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SellerServiceImpl implements SellerService{

	private final SellerRepository sellerRepository;
	private final JwtProvider jwtProvider;
	private final PasswordEncoder passwordEncoder;
	private final AddressRepository addressRepository;
	
	@Override
	public Seller getSellerProfile(String jwt) throws Exception {

		String email = jwtProvider.getEmailFromJwtToken(jwt);
		
		Seller seller = this.getSellerByEmail(email);
		
		return seller;
	}

	@Override
	public Seller createSeller(Seller seller) throws Exception {
		Seller sellerExist = sellerRepository.findByEmail(seller.getEmail());
		if(sellerExist != null) {
			throw new Exception("Seller already exist , please use diffrent email to create seller ...");
		}
		Address saveAddress = addressRepository.save(seller.getPickupAdress());
		
		Seller newSeller = new Seller();
		newSeller.setEmail(seller.getEmail());
		newSeller.setPassword(passwordEncoder.encode(seller.getPassword()));
		newSeller.setSellerName(seller.getSellerName());
		newSeller.setPickupAdress(saveAddress);
		newSeller.setGSTIN(seller.getGSTIN());
		newSeller.setRole(USER_ROLE.ROLE_SELLER);
		newSeller.setMobile(seller.getMobile());
		newSeller.setBankDetails(seller.getBankDetails());
		newSeller.setBuissnessDetails(seller.getBuissnessDetails());
		
		return sellerRepository.save(newSeller);
	}

	@Override
	public Seller getSellerById(Long id) throws SellerException {

		return sellerRepository.findById(id)
				.orElseThrow(()-> new SellerException("Seller not found with id - "+id));
		
	}

	@Override
	public Seller getSellerByEmail(String email) throws Exception {

		Seller seller = sellerRepository.findByEmail(email);
		
		if(seller == null) {
			throw new Exception("Seller not found with email - "+email);
		}
		return seller;
	}

	@Override
	public List<Seller> getAllSeller(AccountStatus status) {
		
		return sellerRepository.findByAccountStatus(status);
	}

	@Override
	public Seller updateSeller(Long id, Seller seller) throws Exception {
		Seller existingSeller = this.getSellerById(id);
		
		if(seller.getSellerName() != null) {
			existingSeller.setSellerName(seller.getSellerName());
		}
		
		if( seller.getMobile() != null) {
			existingSeller.setMobile(seller.getMobile());
		}
		
		if(seller.getEmail() != null) {
			existingSeller.setEmail(seller.getEmail());
		}
		
		if(seller.getBuissnessDetails() != null && seller.getBuissnessDetails().getBuisnessName() != null) {
			existingSeller.getBuissnessDetails().setBuisnessName(seller.getBuissnessDetails().getBuisnessName());
		}
		
		if(seller.getBankDetails() != null
				&& seller.getBankDetails().getAccountHolderName() != null
				&& seller.getBankDetails().getAccountNumber() != null
				&& seller.getBankDetails().getIfscCode() != null) {
			
			existingSeller.getBankDetails().setAccountHolderName(
					seller.getBankDetails().getAccountHolderName());
			
			existingSeller.getBankDetails().setAccountNumber(
					seller.getBankDetails().getAccountNumber());
			
			existingSeller.getBankDetails().setIfscCode(
					seller.getBankDetails().getIfscCode());
		}
		
		if(seller.getPickupAdress() != null
				&& seller.getPickupAdress().getAddress() != null
				&& seller.getPickupAdress().getCity() != null
				&& seller.getPickupAdress().getMobile() != null
				&& seller.getPickupAdress().getState() != null)
		{
			existingSeller.getPickupAdress().setAddress(seller.getPickupAdress().getAddress());
			existingSeller.getPickupAdress().setCity(seller.getPickupAdress().getCity());
			existingSeller.getPickupAdress().setMobile(seller.getPickupAdress().getMobile());
			existingSeller.getPickupAdress().setState(seller.getPickupAdress().getState());
		}
		
		if(seller.getGSTIN() != null) {
			existingSeller.setGSTIN(seller.getGSTIN());
		}
		
		return sellerRepository.save(existingSeller);
	}

	@Override
	public void deleteSeller(Long id) throws Exception {
		
		Seller seller = this.getSellerById(id);
		
		sellerRepository.deleteById(id);
		
	}

	@Override
	public Seller verifyEmail(String email, String otp) throws Exception {
		Seller seller = getSellerByEmail(email);
		
		seller.setIsEmailVerified(true);
		
		return sellerRepository.save(seller);
	}

	@Override
	public Seller updateSellerAccountStatus(Long sellerId, AccountStatus status) throws Exception {
		
		Seller seller = getSellerById(sellerId);
		
		seller.setAccountStatus(status);
		
		return sellerRepository.save(seller);	}

}
