package com.suraj.ecommerce_multivendor.Service.impl;

import org.springframework.stereotype.Service;

import com.suraj.ecommerce_multivendor.Service.SellerReportService;
import com.suraj.ecommerce_multivendor.modal.Seller;
import com.suraj.ecommerce_multivendor.modal.SellerReport;
import com.suraj.ecommerce_multivendor.repository.SellerReportRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SellerReportServiceImpl implements SellerReportService{

	private final SellerReportRepository sellerReportRepository;
	
	@Override
	public SellerReport getSellerReport(Seller seller) {
		
		SellerReport sr = sellerReportRepository.findBySellerId(seller.getId());
		
		if(sr == null) {
			SellerReport newReport = new SellerReport();
			newReport.setSeller(seller);
			return sellerReportRepository.save(newReport);
		}
		
		return sr;
	}

	@Override
	public SellerReport updateSellerReport(SellerReport sellerReport) {
		
		return sellerReportRepository.save(sellerReport);
	}

	
}
