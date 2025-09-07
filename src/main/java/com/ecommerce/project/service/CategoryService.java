package com.ecommerce.project.service;

import java.util.List;

import com.ecommerce.project.payload.CategoryDTO;
import com.ecommerce.project.payload.CategoryResponse;
import org.springframework.http.ResponseEntity;

import com.ecommerce.project.model.Category;

public interface CategoryService {

	CategoryResponse getAllCategories(Integer pageNumber , Integer pageSize , String sortBy ,String sortOreder);

	CategoryDTO createCategory(CategoryDTO category);

	CategoryDTO deleteCategory(Long categoryID);

	CategoryDTO updateCategory(Long categoryID, CategoryDTO category);

}
