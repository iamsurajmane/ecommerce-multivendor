package com.suraj.ecommerce_multivendor.Service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.suraj.ecommerce_multivendor.Service.ProductService;
import com.suraj.ecommerce_multivendor.exceptions.ProductException;
import com.suraj.ecommerce_multivendor.modal.Category;
import com.suraj.ecommerce_multivendor.modal.Product;
import com.suraj.ecommerce_multivendor.modal.Seller;
import com.suraj.ecommerce_multivendor.request.CreateProductRequest;
import com.suraj.ecommerce_multivendor.repository.CategoryRepository;
import com.suraj.ecommerce_multivendor.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

	private final ProductRepository productRepository;
	private final CategoryRepository categoryRepository;
	
	
	@Override
	public Product createProduct(CreateProductRequest req, Seller seller) {
		
		if (req.getCategory1() == null || req.getCategory1().isBlank()
	            || req.getCategory2() == null || req.getCategory2().isBlank()
	            || req.getCategory3() == null || req.getCategory3().isBlank()) {

	        throw new IllegalArgumentException(
	                "Category1, Category2 and Category3 are required");
	    }
		
		Category category1 = categoryRepository.findByCategoryId(req.getCategory1());
		
		if(category1 == null) {
			Category category = new Category();
			category.setCategoryId(req.getCategory1());
			category.setLevel(1);
			category1 = categoryRepository.save(category);
		}
		
		Category category2 = categoryRepository.findByCategoryId(req.getCategory2());
		
		if(category2 == null) {
			Category category = new Category();
			category.setCategoryId(req.getCategory2());
			category.setLevel(2);
			category.setParentCategory(category1);
			category2 = categoryRepository.save(category);
		}
		
		Category category3 = categoryRepository.findByCategoryId(req.getCategory3());
		
		if(category3 == null) {
			Category category = new Category();
			category.setCategoryId(req.getCategory3());
			category.setLevel(3);
			category.setParentCategory(category2);
			category3 = categoryRepository.save(category);
		}
		
		int discountPercentage = calculateDiscountPercentage(req.getMrpPrice() , req.getSellingPrice());
		
		Product product = new Product();
		product.setSeller(seller);
		product.setCategory(category3);
		product.setDescription(req.getDescripition());
		product.setCreatedAt(LocalDateTime.now());
		product.setTitle(req.getTitle());
		product.setColor(req.getColor());
		product.setSellingPrice(req.getSellingPrice());
		product.setImages(req.getImages());
		product.setMrpPrice(req.getMrpPrice());
		product.setSizes(req.getSizes());
		product.setDiscountPercent(discountPercentage);
		
		return productRepository.save(product);
	}

	private int calculateDiscountPercentage(int mrpPrice, int sellingPrice) {
		if(mrpPrice <= 0) {
			throw new IllegalArgumentException("Actual price must be greater that zero...");
		}
		double discount = mrpPrice - sellingPrice;
		double discountPercentage = (discount/mrpPrice)*100;
		return (int)discountPercentage;
	}

	@Override
	public void deleteProduct(Long productId) throws ProductException {
		Product product = this.findProductById(productId);
		productRepository.deleteById(productId);
		
	}

	@Override
	public Product updateProduct(Long productId, Product product) throws ProductException {
		findProductById(productId);
		product.setId(productId);
		
		return productRepository.save(product);
	}

	@Override
	public Product findProductById(Long productId) throws ProductException {
		
		return productRepository.findById(productId).orElseThrow(()->
				new ProductException("Product not found with id - "+productId));
	}

	@Override
	public List<Product> searchproducts(String query) {
		return productRepository.searchProduct(query);
	}

	@Override
	public Page<Product> getAllProducts(String category, String brand, String color, String sizes, Integer minPrice,
			Integer maxPrice, Integer minDiscount, String sort, String stock, Integer pageNumber) {

		Specification<Product> spec = (root,query,criteriaBuilder)->{
			List<Predicate> predicate = new ArrayList<>();
			
			if(category != null) {
				Join<Product , Category> categoryJoin = root.join("category");
				predicate.add(criteriaBuilder.equal(categoryJoin.get("categoryId"),category));
			}
			
			if(color != null && !color.isEmpty()) {
//				System.out.println("color" + color);
				predicate.add(criteriaBuilder.equal(root.get("color"),color));
			}
			
			if(sizes != null && !sizes.isEmpty()) {
				predicate.add(criteriaBuilder.equal(root.get("sizes"),sizes));
			}
			
			if(minPrice != null) {
				predicate.add(criteriaBuilder.greaterThanOrEqualTo(root.get("sellingPrice"),minPrice));
			}
			
			if(maxPrice != null) {
				predicate.add(criteriaBuilder.lessThanOrEqualTo(root.get("sellingPrice"),maxPrice));
			}
			
			if(minDiscount != null) {
				predicate.add(criteriaBuilder.greaterThanOrEqualTo(root.get("discountPercentage"),minDiscount));
			}
			
			if(brand != null && !brand.isEmpty()) {
			    predicate.add(criteriaBuilder.equal(root.get("brand"), brand));
			}
			
			if(stock != null) {
				predicate.add(criteriaBuilder.equal(root.get("stock"),stock));
			}
			
			return criteriaBuilder.and(predicate.toArray(new Predicate[0]));
		};
		
		Pageable pageable;
		if(sort != null && !sort.isEmpty()) {
			switch(sort) {
				case "price_low":
					pageable = PageRequest.of(pageNumber!=null ? pageNumber:0, 10,
							Sort.by("sellingPrice").ascending());
					break;
					
				case "price_high":
					pageable = PageRequest.of(pageNumber!=null ? pageNumber:0, 10,
							Sort.by("sellingPrice").descending());
					break;
					
				default :
					pageable = PageRequest.of(pageNumber!=null ? pageNumber:0, 10,Sort.unsorted());
					break;
			}
		}
		else {
			pageable = PageRequest.of(pageNumber!=null? pageNumber:0, 10,
					Sort.unsorted());
		}
		return productRepository.findAll(spec,pageable);
	}

	@Override
	public List<Product> getProductBySellerId(Long sellerId) {

		return productRepository.findBySellerId(sellerId);
	}

}
