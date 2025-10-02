package com.ecommerce.project.service;

import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.project.payload.ProductDTO;
import com.ecommerce.project.payload.ProductResponse;

public interface ProductService {

    // Create a new product for a category
    ProductDTO addProduct(Long categoryId, ProductDTO productDTO);

    // Get all products
    ProductResponse getAllProducts();

    // Get products by category
    ProductResponse getProductsByCategory(Long categoryId);

    // Search products by keyword
    ProductResponse searchProductByKeyword(String keyword);

    // Update an existing product
    ProductDTO updateProduct(Long productId, ProductDTO productDTO);

    // Delete a product
    ProductDTO deleteProduct(Long productId);

	ProductDTO updateProductImage(Long productId, MultipartFile imageFile);
}
