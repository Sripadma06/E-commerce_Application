package com.ecommerce.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.ecommerce.dto.ProductRequestDTO;
import com.ecommerce.dto.ProductResponseDTO;
import com.ecommerce.entity.Category;
import com.ecommerce.entity.Product;
import com.ecommerce.exception.NoProductsAvailableException;
import com.ecommerce.exception.NoRecordsAvailableException;
import com.ecommerce.exception.ProductNotFoundException;
import com.ecommerce.repository.CategoryRepository;
import com.ecommerce.repository.ProductRepository;
	import com.ecommerce.util.ResponseStructure;

	@Service
	public class ProductService {

		@Autowired
		private ProductRepository productRepository;
		
		@Autowired
		private CategoryRepository categoryRepository;

		// ===================== SAVE PRODUCT =====================

		public ResponseStructure<ProductResponseDTO> saveProduct(ProductRequestDTO requestDTO) {

			// Check whether category exists
			Category category = categoryRepository.findById(requestDTO.getCategoryId())
					.orElseThrow(() ->
							new NoRecordsAvailableException("Category not found"));

			// Convert DTO to Entity
			Product product = mapToEntity(requestDTO);

			// Associate the product with the category
			product.setCategory(category);
			
			System.out.println("================================");
			System.out.println("Category ID : " + category.getId());
			System.out.println("Category Name : " + category.getName());
			System.out.println("Product Category : " + product.getCategory());
			System.out.println("================================");

			// Save the product
			Product savedProduct = productRepository.save(product);

			// Entity -> ResponseDTO
			ProductResponseDTO responseDTO = mapToResponseDTO(savedProduct);

			ResponseStructure<ProductResponseDTO> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.CREATED.value());
			res.setMessage("Product saved successfully");
			res.setData(responseDTO);

			return res;
		}

		// ===================== SAVE MULTIPLE PRODUCTS =====================

		public ResponseStructure<List<ProductResponseDTO>> saveProducts(List<ProductRequestDTO> requestDTOs) {

			List<Product> products = new ArrayList<>();

			// Convert every RequestDTO into Entity
			for (ProductRequestDTO dto : requestDTOs) {
				products.add(mapToEntity(dto));
			}

			// Save all products
			List<Product> savedProducts = productRepository.saveAll(products);

			List<ProductResponseDTO> responseDTOs = new ArrayList<>();

			// Convert every Entity into ResponseDTO
			for (Product product : savedProducts) {
				responseDTOs.add(mapToResponseDTO(product));
			}

			ResponseStructure<List<ProductResponseDTO>> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.CREATED.value());
			res.setMessage("Products saved successfully");
			res.setData(responseDTOs);

			return res;
		}

		// ===================== HELPER METHODS =====================

		// RequestDTO -> Entity
		private Product mapToEntity(ProductRequestDTO dto) {

			Product product = new Product();

			product.setName(dto.getName());
			product.setBrand(dto.getBrand());
			product.setDescription(dto.getDescription());
			product.setPrice(dto.getPrice());
			product.setQuantity(dto.getQuantity());
			product.setRating(dto.getRating());
			product.setAvailability(dto.getAvailability());

			return product;
		}

		// Entity -> ResponseDTO
		private ProductResponseDTO mapToResponseDTO(Product product) {

			ProductResponseDTO dto = new ProductResponseDTO();

			dto.setId(product.getId());
			dto.setName(product.getName());
			dto.setBrand(product.getBrand());
			dto.setDescription(product.getDescription());
			dto.setPrice(product.getPrice());
			dto.setQuantity(product.getQuantity());
			dto.setRating(product.getRating());
			dto.setAvailability(product.getAvailability());

			if(product.getCategory()!=null) {
				dto.setCategoryId(product.getCategory().getId());
				dto.setCategoryName(product.getCategory().getName());
			}

			return dto;
		}
		
		// ===================== GET ALL PRODUCTS =====================

		public ResponseStructure<List<ProductResponseDTO>> getAllProducts() {

			List<Product> products = productRepository.findAll();

			if (products.isEmpty()) {
				throw new NoProductsAvailableException("No products available");
			}

			List<ProductResponseDTO> responseDTOs = new ArrayList<>();

			for (Product product : products) {
				responseDTOs.add(mapToResponseDTO(product));
			}

			ResponseStructure<List<ProductResponseDTO>> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("All products retrieved successfully");
			res.setData(responseDTOs);

			return res;
		}
		
		// ===================== GET PRODUCT BY ID =====================

		public ResponseStructure<ProductResponseDTO> getProductById(Integer id) {

			Optional<Product> opt = productRepository.findById(id);

			if (opt.isEmpty()) {
				throw new ProductNotFoundException("Product with ID " + id + " not found");
			}

			ResponseStructure<ProductResponseDTO> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Product retrieved successfully");
			res.setData(mapToResponseDTO(opt.get()));

			return res;
		}
		
		// ===================== DELETE PRODUCT =====================

		public ResponseStructure<String> deleteProduct(Integer id) {

			Optional<Product> opt = productRepository.findById(id);

			if (opt.isEmpty()) {
				throw new ProductNotFoundException("Product with ID " + id + " not found");
			}

			productRepository.delete(opt.get());

			ResponseStructure<String> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Product deleted successfully");
			res.setData("Success");

			return res;
		}
		
		// ===================== UPDATE PRODUCT (PUT) =====================

		public ResponseStructure<ProductResponseDTO> updateProduct(ProductRequestDTO requestDTO) {

			// Check whether ID is passed or not
			if (requestDTO.getId() == null) {
				throw new IllegalArgumentException("Product ID must be provided");
			}

			// Check whether product exists or not
			Optional<Product> opt = productRepository.findById(requestDTO.getId());

			if (opt.isEmpty()) {
				throw new ProductNotFoundException(
						"Product with ID " + requestDTO.getId() + " not found");
			}

			// DTO -> Entity
			Product product = mapToEntity(requestDTO);

			// Set ID manually
			product.setId(requestDTO.getId());

			// Save updated product
			Product updatedProduct = productRepository.save(product);

			// Entity -> DTO
			ProductResponseDTO responseDTO = mapToResponseDTO(updatedProduct);

			ResponseStructure<ProductResponseDTO> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Product updated successfully");
			res.setData(responseDTO);

			return res;
		}
		
		// ===================== UPDATE PRODUCT (PATCH) =====================

		public ResponseStructure<ProductResponseDTO> updateProduct(
				Integer id,
				Map<String, Object> data) {

			Optional<Product> opt = productRepository.findById(id);

			if (opt.isEmpty()) {
				throw new ProductNotFoundException(
						"Product with ID " + id + " not found");
			}

			Product product = opt.get();

			for (Map.Entry<String, Object> entry : data.entrySet()) {

				String key = entry.getKey();

				Object value = entry.getValue();

				switch (key) {

				case "name":
					product.setName((String) value);
					break;

				case "brand":
					product.setBrand((String) value);
					break;

				case "description":
					product.setDescription((String) value);
					break;

				case "price":
					product.setPrice(Double.valueOf(value.toString()));
					break;

				case "quantity":
					product.setQuantity((Integer) value);
					break;

				case "rating":
					product.setRating(Double.valueOf(value.toString()));
					break;

				case "availability":
					product.setAvailability((Boolean) value);
					break;
				}
			}
			Product updatedProduct = productRepository.save(product);
			ProductResponseDTO responseDTO = mapToResponseDTO(updatedProduct);
			ResponseStructure<ProductResponseDTO> res = new ResponseStructure<>();
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Product updated successfully");
			res.setData(responseDTO);
			return res;
		}
		// ===================== GET BY NAME =====================

		public ResponseStructure<List<ProductResponseDTO>> getByName(String name) {

			List<Product> products = productRepository.findByName(name);

			if (products.isEmpty()) {
				throw new NoProductsAvailableException("No products found with name " + name);
			}

			List<ProductResponseDTO> responseDTOs = new ArrayList<>();

			for (Product product : products) {
				responseDTOs.add(mapToResponseDTO(product));
			}

			ResponseStructure<List<ProductResponseDTO>> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Products retrieved successfully");
			res.setData(responseDTOs);

			return res;
		}
		
		// ===================== GET BY BRAND =====================

		public ResponseStructure<List<ProductResponseDTO>> getByBrand(String brand) {

			List<Product> products = productRepository.findByBrand(brand);

			if (products.isEmpty()) {
				throw new NoProductsAvailableException("No products found with brand " + brand);
			}

			List<ProductResponseDTO> responseDTOs = new ArrayList<>();

			for (Product product : products) {
				responseDTOs.add(mapToResponseDTO(product));
			}

			ResponseStructure<List<ProductResponseDTO>> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Products retrieved successfully");
			res.setData(responseDTOs);

			return res;
		}
		
		// ===================== GET BY PRICE =====================

		public ResponseStructure<List<ProductResponseDTO>> getByPrice(Double price) {

			List<Product> products = productRepository.findByPrice(price);

			if (products.isEmpty()) {
				throw new NoProductsAvailableException("No products found with price " + price);
			}

			List<ProductResponseDTO> responseDTOs = new ArrayList<>();

			for (Product product : products) {
				responseDTOs.add(mapToResponseDTO(product));
			}

			ResponseStructure<List<ProductResponseDTO>> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Products retrieved successfully");
			res.setData(responseDTOs);

			return res;
		}
		
		// ===================== GET BY PRICE BETWEEN =====================

		public ResponseStructure<List<ProductResponseDTO>> getByPriceBetween(Double startPrice, Double endPrice) {

			List<Product> products = productRepository.findByPriceBetween(startPrice, endPrice);

			if (products.isEmpty()) {
				throw new NoProductsAvailableException(
						"No products found between ₹" + startPrice + " and ₹" + endPrice);
			}

			List<ProductResponseDTO> responseDTOs = new ArrayList<>();

			for (Product product : products) {
				responseDTOs.add(mapToResponseDTO(product));
			}

			ResponseStructure<List<ProductResponseDTO>> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Products retrieved successfully");
			res.setData(responseDTOs);

			return res;
		}
		
		// ===================== GET BY QUANTITY GREATER THAN =====================

		public ResponseStructure<List<ProductResponseDTO>> getByQuantityGreaterThan(Integer quantity) {

			List<Product> products = productRepository.findByQuantityGreaterThan(quantity);

			if (products.isEmpty()) {
				throw new NoProductsAvailableException(
						"No products found with quantity greater than " + quantity);
			}

			List<ProductResponseDTO> responseDTOs = new ArrayList<>();

			for (Product product : products) {
				responseDTOs.add(mapToResponseDTO(product));
			}

			ResponseStructure<List<ProductResponseDTO>> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Products retrieved successfully");
			res.setData(responseDTOs);

			return res;
		}
		
		// ===================== GET AVAILABLE PRODUCTS =====================

		public ResponseStructure<List<ProductResponseDTO>> getAvailableProducts() {

			List<Product> products = productRepository.findByAvailabilityTrue();

			if (products.isEmpty()) {
				throw new NoProductsAvailableException("No available products found");
			}

			List<ProductResponseDTO> responseDTOs = new ArrayList<>();

			for (Product product : products) {
				responseDTOs.add(mapToResponseDTO(product));
			}

			ResponseStructure<List<ProductResponseDTO>> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Available products retrieved successfully");
			res.setData(responseDTOs);

			return res;
		}
		
		// ===================== GET PRODUCTS BY RATING =====================

		public ResponseStructure<List<ProductResponseDTO>> getProductsByRating(Double rating) {

			List<Product> products = productRepository.getProductsByRating(rating);

			if (products.isEmpty()) {
				throw new NoProductsAvailableException(
						"No products found with rating greater than or equal to " + rating);
			}

			List<ProductResponseDTO> responseDTOs = new ArrayList<>();

			for (Product product : products) {
				responseDTOs.add(mapToResponseDTO(product));
			}

			ResponseStructure<List<ProductResponseDTO>> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Products retrieved successfully");
			res.setData(responseDTOs);

			return res;
		}
		
		// ===================== GET PRODUCTS BY BRAND AND PRICE =====================

		public ResponseStructure<List<ProductResponseDTO>> getProductsByBrandAndPrice(
				String brand,
				Double startPrice,
				Double endPrice) {

			List<Product> products = productRepository.getProductsByBrandAndPrice(
					brand, startPrice, endPrice);

			if (products.isEmpty()) {
				throw new NoProductsAvailableException(
						"No products found for brand " + brand);
			}

			List<ProductResponseDTO> responseDTOs = new ArrayList<>();

			for (Product product : products) {
				responseDTOs.add(mapToResponseDTO(product));
			}

			ResponseStructure<List<ProductResponseDTO>> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Products retrieved successfully");
			res.setData(responseDTOs);

			return res;
		}
		
		// ===================== SEARCH PRODUCTS =====================

		public ResponseStructure<List<ProductResponseDTO>> searchProducts(String keyword) {

			List<Product> products = productRepository.searchByName(keyword);

			if (products.isEmpty()) {
				throw new NoProductsAvailableException(
						"No products found for keyword " + keyword);
			}

			List<ProductResponseDTO> responseDTOs = new ArrayList<>();

			for (Product product : products) {
				responseDTOs.add(mapToResponseDTO(product));
			}

			ResponseStructure<List<ProductResponseDTO>> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Products retrieved successfully");
			res.setData(responseDTOs);

			return res;
		}
		
		// ===================== AVAILABLE PRODUCTS ORDER BY PRICE =====================

		public ResponseStructure<List<ProductResponseDTO>> getAvailableProductsOrderByPrice() {

			List<Product> products = productRepository.getAvailableProductsOrderByPrice();

			if (products.isEmpty()) {
				throw new NoProductsAvailableException("No available products found");
			}

			List<ProductResponseDTO> responseDTOs = new ArrayList<>();

			for (Product product : products) {
				responseDTOs.add(mapToResponseDTO(product));
			}

			ResponseStructure<List<ProductResponseDTO>> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Available products retrieved successfully");
			res.setData(responseDTOs);

			return res;
		}
		
}