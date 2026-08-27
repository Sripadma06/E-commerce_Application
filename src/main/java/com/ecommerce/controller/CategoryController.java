package com.ecommerce.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.dto.CategoryRequestDTO;
import com.ecommerce.dto.CategoryResponseDTO;
import com.ecommerce.service.CategoryService;
import com.ecommerce.util.ResponseStructure;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

	@Autowired
	private CategoryService categoryService;

	// ===================== SAVE CATEGORY =====================

	@PostMapping
	public ResponseEntity<ResponseStructure<CategoryResponseDTO>> saveCategory(
			@RequestBody CategoryRequestDTO requestDTO) {

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(categoryService.saveCategory(requestDTO));
	}

	// ===================== SAVE MULTIPLE CATEGORIES =====================

	@PostMapping("/all")
	public ResponseEntity<ResponseStructure<List<CategoryResponseDTO>>> saveCategories(
			@RequestBody List<CategoryRequestDTO> requestDTOs) {

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(categoryService.saveCategories(requestDTOs));
	}
	
	// ===================== GET ALL CATEGORIES =====================

	@GetMapping
	public ResponseEntity<ResponseStructure<List<CategoryResponseDTO>>> getAllCategories() {

		return ResponseEntity.ok(categoryService.getAllCategories());
	}
	
	// ===================== GET CATEGORY BY ID =====================

	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<CategoryResponseDTO>> getCategoryById(
			@PathVariable Integer id) {

		return ResponseEntity.ok(categoryService.getCategoryById(id));
	}
	
	// ===================== DELETE CATEGORY =====================

	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteCategory(
			@PathVariable Integer id) {

		return ResponseEntity.ok(categoryService.deleteCategory(id));
	}
	
	// ===================== UPDATE CATEGORY (PUT) =====================

	@PutMapping
	public ResponseEntity<ResponseStructure<CategoryResponseDTO>> updateCategory(
			@RequestBody CategoryRequestDTO requestDTO) {

		return ResponseEntity.ok(categoryService.updateCategory(requestDTO));
	}
	
	// ===================== UPDATE CATEGORY (PATCH) =====================

	@PatchMapping("/{id}")
	public ResponseEntity<ResponseStructure<CategoryResponseDTO>> updateCategory(
			@PathVariable Integer id,
			@RequestBody Map<String, Object> data) {

		return ResponseEntity.ok(categoryService.updateCategory(id, data));
	}
	

}