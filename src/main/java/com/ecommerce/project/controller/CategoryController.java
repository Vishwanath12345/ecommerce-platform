package com.ecommerce.project.controller;

import com.ecommerce.project.config.AppConstants;
import com.ecommerce.project.payload.CategoryDTO;
import com.ecommerce.project.payload.CategoryResponse;
import com.ecommerce.project.service.CategoryService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/public/categories")
@Validated
public class CategoryController {

	private final CategoryService categoryService;
	private final ModelMapper modelMapper;

	public CategoryController(CategoryService categoryService, ModelMapper modelMapper) {
		this.categoryService = categoryService;
		this.modelMapper = modelMapper;
	}

	

	@GetMapping
	public ResponseEntity<CategoryResponse> getAllCategories(
	        @RequestParam (defaultValue = AppConstants.PAGE_NUMBER)Integer pageNumber,
	        @RequestParam(defaultValue = AppConstants.PAGE_SIZE) Integer pageSize,
	        @RequestParam(defaultValue = AppConstants.SORT_BY) String sortBy,
	        @RequestParam(defaultValue = AppConstants.SORT_ORDER) String sortOrder
	) {
	    CategoryResponse response = categoryService.getAllCategories(pageNumber, pageSize ,sortBy ,sortOrder  );
	    return ResponseEntity.ok(response);
	}


	@PostMapping
	public ResponseEntity<CategoryDTO> createCategory(@Valid @RequestBody CategoryDTO categoryDTO) {
		CategoryDTO savedCategory = categoryService.createCategory(categoryDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedCategory);
	}

	@PutMapping("/{categoryId}")
	public ResponseEntity<CategoryDTO> updateCategory(@PathVariable Long categoryId,
			@Valid @RequestBody CategoryDTO categoryDTO) {
		CategoryDTO updatedCategory = categoryService.updateCategory(categoryId, categoryDTO);
		return ResponseEntity.ok(updatedCategory);
	}

	@DeleteMapping("/{categoryId}")
	public ResponseEntity<CategoryDTO> deleteCategory(@PathVariable Long categoryId) {
		CategoryDTO deleteCategory = categoryService.deleteCategory(categoryId);
		return ResponseEntity.ok(deleteCategory);
	}
}
