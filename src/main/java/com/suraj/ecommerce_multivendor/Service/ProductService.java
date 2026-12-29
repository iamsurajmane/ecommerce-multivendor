package com.suraj.ecommerce_multivendor.Service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.suraj.ecommerce_multivendor.exceptions.ProductException;
import com.suraj.ecommerce_multivendor.modal.Product;
import com.suraj.ecommerce_multivendor.modal.Seller;
import com.suraj.ecommerce_multivendor.request.CreateProductRequest;

public interface ProductService {

	public Product createProduct(CreateProductRequest req,Seller seller);
	public void deleteProduct(Long productId) throws ProductException;
	public Product updateProduct(Long productId , Product product) throws ProductException;
	Product findProductById(Long productId) throws ProductException;
	List<Product> searchproducts(String query);
	public Page<Product> getAllProducts(
			String categor,
			String brand,
			String color,
			String sizes,
			Integer minPrice,
			Integer maxPrice,
			Integer minDiscount,
			String sort,
			String stock,
			Integer pageNumber		
	);
	List<Product> getProductBySellerId(Long sellerId);
}
