package com.suraj.ecommerce_multivendor.Service;

import com.suraj.ecommerce_multivendor.modal.Seller;
import com.suraj.ecommerce_multivendor.modal.SellerReport;

public interface SellerReportService {

	SellerReport getSellerReport(Seller seller);
	SellerReport updateSellerReport(SellerReport sellerReport);
}
