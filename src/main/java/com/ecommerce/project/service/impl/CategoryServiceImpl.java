package com.ecommerce.project.service.impl;

import com.ecommerce.project.exceptions.APIException;
import com.ecommerce.project.model.Category;
import com.ecommerce.project.payload.CategoryDTO;
import com.ecommerce.project.payload.CategoryResponse;
import com.ecommerce.project.repositories.CategoryRepository;
import com.ecommerce.project.service.CategoryService;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import javax.swing.SortOrder;

@Service
public class CategoryServiceImpl implements CategoryService {
	
	private static final Logger logger = LoggerFactory.getLogger(CategoryServiceImpl.class);

	

	@Autowired
	private CategoryRepository categoryRepository;

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {

		 logger.info("Fetching categories | pageNumber={} | pageSize={} | sortBy={} | sortOrder={}",
		            pageNumber, pageSize, sortBy, sortOrder);
		
		Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending()
				: Sort.by(sortBy).descending();

		Pageable pageDetails = PageRequest.of(pageNumber, pageSize, sortByAndOrder);
		Page<Category> categoryPage = categoryRepository.findAll(pageDetails);

		if (categoryPage.isEmpty()) {
			throw new APIException("No categories exist in the database.");
		}

		List<CategoryDTO> categoryDTOS = categoryPage.getContent().stream()
				.map(category -> modelMapper.map(category, CategoryDTO.class)).toList();

		CategoryResponse categoryResponse = new CategoryResponse();
		categoryResponse.setContent(categoryDTOS);
		categoryResponse.setPageNumber(categoryPage.getNumber());
		categoryResponse.setPageSize(categoryPage.getSize());
		categoryResponse.setTotalElements(categoryPage.getTotalElements());
		categoryResponse.setTotalPages(categoryPage.getTotalPages());
		categoryResponse.setLastPage(categoryPage.isLast());

		return categoryResponse;
	}

	@Override
	public CategoryDTO createCategory(CategoryDTO categoryDTO) {
		Category categoryEntity = modelMapper.map(categoryDTO, Category.class);
		Category existingCategory = categoryRepository.findByCategoryName(categoryEntity.getCategoryName());
		if (existingCategory != null) {
			throw new APIException("Category already exists with name " + existingCategory.getCategoryName());
		}
		Category savedCategory = categoryRepository.save(categoryEntity);
		return modelMapper.map(savedCategory, CategoryDTO.class);
	}

	@Override
	public CategoryDTO deleteCategory(Long categoryId) {
		if (!categoryRepository.existsById(categoryId)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found with id " + categoryId);
		}
		Optional<Category> optional = categoryRepository.findById(categoryId);
		Category category = optional.get();

		categoryRepository.deleteById(categoryId);

		return modelMapper.map(category, CategoryDTO.class);
	}

	@Override
	public CategoryDTO updateCategory(Long categoryId, CategoryDTO updatedCategory) {
		CategoryDTO categoryModel = modelMapper.map(updatedCategory, CategoryDTO.class);

		Category existingCategory = categoryRepository.findById(categoryId).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "category not found with id : " + categoryId));

		existingCategory.setCategoryName(categoryModel.getCategoryName());
		categoryRepository.save(existingCategory);
		return modelMapper.map(existingCategory, CategoryDTO.class);

	}

}
