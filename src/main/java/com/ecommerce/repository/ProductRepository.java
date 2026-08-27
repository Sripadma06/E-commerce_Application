package com.ecommerce.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ecommerce.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
	
	List<Product> findByName(String name);
	
	List<Product> findByBrand(String brand);
	
	List<Product> findByPrice(Double price);
	
	List<Product> findByPriceBetween(Double startPrice, Double endPrice);
	
	List<Product> findByQuantityGreaterThan(Integer quantity);
	
	List<Product> findByAvailabilityTrue();
	
	
	@Query("SELECT p FROM Product p WHERE p.rating >= ?1")
	List<Product> getProductsByRating(Double rating);

	@Query("SELECT p FROM Product p WHERE p.rating BETWEEN ?1 AND ?2")
	List<Product> getProductsByRatingBetween(Double start, Double end);
	
	@Query("SELECT p FROM Product p WHERE p.brand=?1 AND p.price BETWEEN ?2 AND ?3")
	List<Product> getProductsByBrandAndPrice(String brand,Double startPrice,Double endPrice);
	
	@Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', ?1, '%'))")
	List<Product> searchByName(String keyword);
	
	@Query("SELECT p FROM Product p WHERE p.availability=true ORDER BY p.price ASC")
	List<Product> getAvailableProductsOrderByPrice();
}