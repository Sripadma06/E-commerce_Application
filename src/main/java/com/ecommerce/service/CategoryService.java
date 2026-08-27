package com.ecommerce.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.ecommerce.dto.CategoryRequestDTO;
import com.ecommerce.dto.CategoryResponseDTO;
import com.ecommerce.entity.Category;
import com.ecommerce.exception.NoRecordsAvailableException;
import com.ecommerce.repository.CategoryRepository;
import com.ecommerce.util.ResponseStructure;


@Service
public class CategoryService {

	@Autowired
	private CategoryRepository categoryRepository;
	
	// ===================== SAVE CATEGORY =====================

		public ResponseStructure<CategoryResponseDTO> saveCategory(CategoryRequestDTO requestDTO) {

			Category category = mapToEntity(requestDTO);

			Category savedCategory = categoryRepository.save(category);

			CategoryResponseDTO responseDTO = mapToResponseDTO(savedCategory);

			ResponseStructure<CategoryResponseDTO> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.CREATED.value());
			res.setMessage("Category saved successfully");
			res.setData(responseDTO);

			return res;
		}
		
		// ===================== SAVE MULTIPLE CATEGORIES =====================

		public ResponseStructure<List<CategoryResponseDTO>> saveCategories(
				List<CategoryRequestDTO> requestDTOs) {

			List<Category> categories = new ArrayList<>();

			for (CategoryRequestDTO dto : requestDTOs) {
				categories.add(mapToEntity(dto));
			}

			List<Category> savedCategories = categoryRepository.saveAll(categories);

			List<CategoryResponseDTO> responseDTOs = new ArrayList<>();

			for (Category category : savedCategories) {
				responseDTOs.add(mapToResponseDTO(category));
			}

			ResponseStructure<List<CategoryResponseDTO>> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.CREATED.value());
			res.setMessage("Categories saved successfully");
			res.setData(responseDTOs);

			return res;
		}

		// ===================== HELPER METHODS =====================

		private Category mapToEntity(CategoryRequestDTO dto) {

			Category category = new Category();

			category.setName(dto.getName());
			category.setDescription(dto.getDescription());

			return category;
		}

		private CategoryResponseDTO mapToResponseDTO(Category category) {

			CategoryResponseDTO dto = new CategoryResponseDTO();

			dto.setId(category.getId());
			dto.setName(category.getName());
			dto.setDescription(category.getDescription());

			return dto;
		}

		// ===================== GET ALL CATEGORIES =====================

		public ResponseStructure<List<CategoryResponseDTO>> getAllCategories() {

			List<Category> categories = categoryRepository.findAll();

			if (categories.isEmpty()) {
				throw new NoRecordsAvailableException("No categories available");
			}

			List<CategoryResponseDTO> responseDTOs = new ArrayList<>();

			for (Category category : categories) {
				responseDTOs.add(mapToResponseDTO(category));
			}

			ResponseStructure<List<CategoryResponseDTO>> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("All categories retrieved successfully");
			res.setData(responseDTOs);

			return res;
		}
		
		// ===================== GET CATEGORY BY ID =====================

		public ResponseStructure<CategoryResponseDTO> getCategoryById(Integer id) {

			Optional<Category> opt = categoryRepository.findById(id);

			if (opt.isEmpty()) {
				throw new NoRecordsAvailableException("Category with ID " + id + " not found");
			}

			ResponseStructure<CategoryResponseDTO> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Category retrieved successfully");
			res.setData(mapToResponseDTO(opt.get()));

			return res;
		}
		
		// ===================== DELETE CATEGORY =====================

		public ResponseStructure<String> deleteCategory(Integer id) {

			Optional<Category> opt = categoryRepository.findById(id);

			if (opt.isEmpty()) {
				throw new NoRecordsAvailableException("Category with ID " + id + " not found");
			}

			categoryRepository.delete(opt.get());

			ResponseStructure<String> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Category deleted successfully");
			res.setData("Success");

			return res;
		}
		
		// ===================== UPDATE CATEGORY (PUT) =====================

		public ResponseStructure<CategoryResponseDTO> updateCategory(CategoryRequestDTO requestDTO) {

			if (requestDTO.getId() == null) {
				throw new IllegalArgumentException("Category ID must be provided");
			}

			Optional<Category> opt = categoryRepository.findById(requestDTO.getId());

			if (opt.isEmpty()) {
				throw new NoRecordsAvailableException(
						"Category with ID " + requestDTO.getId() + " not found");
			}

			Category category = mapToEntity(requestDTO);

			category.setId(requestDTO.getId());

			Category updatedCategory = categoryRepository.save(category);

			ResponseStructure<CategoryResponseDTO> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Category updated successfully");
			res.setData(mapToResponseDTO(updatedCategory));

			return res;
		}
		
		// ===================== UPDATE CATEGORY (PATCH) =====================

		public ResponseStructure<CategoryResponseDTO> updateCategory(
				Integer id,
				Map<String, Object> data) {

			Optional<Category> opt = categoryRepository.findById(id);

			if (opt.isEmpty()) {
				throw new NoRecordsAvailableException("Category with ID " + id + " not found");
			}

			Category category = opt.get();

			for (Map.Entry<String, Object> entry : data.entrySet()) {

				String key = entry.getKey();
				Object value = entry.getValue();

				switch (key) {

				case "name":
					category.setName((String) value);
					break;

				case "description":
					category.setDescription((String) value);
					break;
				}
			}

			Category updatedCategory = categoryRepository.save(category);

			ResponseStructure<CategoryResponseDTO> res = new ResponseStructure<>();

			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Category updated successfully");
			res.setData(mapToResponseDTO(updatedCategory));

			return res;
		}
		
		

}