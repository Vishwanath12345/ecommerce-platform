package com.ecommerce.project.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.project.model.Category;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long >{

    Category findByCategoryName(String categoryName);
}
