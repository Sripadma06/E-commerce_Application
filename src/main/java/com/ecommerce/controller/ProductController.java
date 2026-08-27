package com.ecommerce.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.dto.ProductRequestDTO;
import com.ecommerce.dto.ProductResponseDTO;
import com.ecommerce.service.ProductService;
import com.ecommerce.util.ResponseStructure;

@RestController
@RequestMapping("/api/product")
public class ProductController {

	@Autowired
	private ProductService productService;

	// ===================== SAVE PRODUCT =====================

	@PostMapping
	public ResponseEntity<ResponseStructure<ProductResponseDTO>> saveProduct(
			@RequestBody ProductRequestDTO requestDTO) {

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(productService.saveProduct(requestDTO));
	}

	// ===================== SAVE MULTIPLE PRODUCTS =====================

	@PostMapping("/all")
	public ResponseEntity<ResponseStructure<List<ProductResponseDTO>>> saveProducts(
			@RequestBody List<ProductRequestDTO> requestDTOs) {

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(productService.saveProducts(requestDTOs));
	}

	// ===================== GET ALL PRODUCTS =====================

	@GetMapping
	public ResponseEntity<ResponseStructure<List<ProductResponseDTO>>> getAllProducts() {

		return ResponseEntity.ok(productService.getAllProducts());
	}

	// ===================== GET PRODUCT BY ID =====================

	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<ProductResponseDTO>> getProductById(
			@PathVariable Integer id) {

		return ResponseEntity.ok(productService.getProductById(id));
	}

	// ===================== DELETE PRODUCT =====================

	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteProduct(
			@PathVariable Integer id) {

		return ResponseEntity.ok(productService.deleteProduct(id));
	}

	// ===================== UPDATE PRODUCT (PUT) =====================

	@PutMapping
	public ResponseEntity<ResponseStructure<ProductResponseDTO>> updateProduct(
			@RequestBody ProductRequestDTO requestDTO) {

		return ResponseEntity.ok(productService.updateProduct(requestDTO));
	}

	// ===================== UPDATE PRODUCT (PATCH) =====================

	@PatchMapping("/{id}")
	public ResponseEntity<ResponseStructure<ProductResponseDTO>> updateProduct(
			@PathVariable Integer id,
			@RequestBody Map<String, Object> data) {

		return ResponseEntity.ok(productService.updateProduct(id, data));
	}

	// ===================== GET BY NAME =====================

	@GetMapping("/name/{name}")
	public ResponseEntity<ResponseStructure<List<ProductResponseDTO>>> getByName(
			@PathVariable String name) {

		return ResponseEntity.ok(productService.getByName(name));
	}

	// ===================== GET BY BRAND =====================

	@GetMapping("/brand/{brand}")
	public ResponseEntity<ResponseStructure<List<ProductResponseDTO>>> getByBrand(
			@PathVariable String brand) {

		return ResponseEntity.ok(productService.getByBrand(brand));
	}

	// ===================== GET BY PRICE =====================

	@GetMapping("/price/{price}")
	public ResponseEntity<ResponseStructure<List<ProductResponseDTO>>> getByPrice(
			@PathVariable Double price) {

		return ResponseEntity.ok(productService.getByPrice(price));
	}

	// ===================== GET BY PRICE BETWEEN =====================

	@GetMapping("/price/{startPrice}/{endPrice}")
	public ResponseEntity<ResponseStructure<List<ProductResponseDTO>>> getByPriceBetween(
			@PathVariable Double startPrice,
			@PathVariable Double endPrice) {

		return ResponseEntity.ok(productService.getByPriceBetween(startPrice, endPrice));
	}

	// ===================== GET BY QUANTITY GREATER THAN =====================

	@GetMapping("/quantity/{quantity}")
	public ResponseEntity<ResponseStructure<List<ProductResponseDTO>>> getByQuantityGreaterThan(
			@PathVariable Integer quantity) {

		return ResponseEntity.ok(productService.getByQuantityGreaterThan(quantity));
	}

	// ===================== GET AVAILABLE PRODUCTS =====================

	@GetMapping("/available")
	public ResponseEntity<ResponseStructure<List<ProductResponseDTO>>> getAvailableProducts() {

		return ResponseEntity.ok(productService.getAvailableProducts());
	}

	// ===================== GET PRODUCTS BY RATING =====================

	@GetMapping("/rating/{rating}")
	public ResponseEntity<ResponseStructure<List<ProductResponseDTO>>> getProductsByRating(
			@PathVariable Double rating) {

		return ResponseEntity.ok(productService.getProductsByRating(rating));
	}

	// ===================== GET PRODUCTS BY BRAND AND PRICE =====================

	@GetMapping("/brand/{brand}/{startPrice}/{endPrice}")
	public ResponseEntity<ResponseStructure<List<ProductResponseDTO>>> getProductsByBrandAndPrice(
			@PathVariable String brand,
			@PathVariable Double startPrice,
			@PathVariable Double endPrice) {

		return ResponseEntity.ok(
				productService.getProductsByBrandAndPrice(brand, startPrice, endPrice));
	}

	// ===================== SEARCH PRODUCTS =====================

	@GetMapping("/search/{keyword}")
	public ResponseEntity<ResponseStructure<List<ProductResponseDTO>>> searchProducts(
			@PathVariable String keyword) {

		return ResponseEntity.ok(productService.searchProducts(keyword));
	}

	// ===================== AVAILABLE PRODUCTS ORDER BY PRICE =====================

	@GetMapping("/available/sort/price")
	public ResponseEntity<ResponseStructure<List<ProductResponseDTO>>> getAvailableProductsOrderByPrice() {

		return ResponseEntity.ok(productService.getAvailableProductsOrderByPrice());
	}
}