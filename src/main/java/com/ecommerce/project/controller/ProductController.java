package com.ecommerce.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.project.payload.ProductDTO;
import com.ecommerce.project.payload.ProductResponse;
import com.ecommerce.project.service.ProductService;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService productService;

    // Add product
    @PostMapping("/admin/categories/{categoryId}/product")
    public ResponseEntity<ProductDTO> addProduct(@RequestBody ProductDTO productDTO,
                                                 @PathVariable Long categoryId) {
        ProductDTO createdProduct = productService.addProduct(categoryId, productDTO);
        return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
    }

    // Get all products
    @GetMapping("/public/products")
    public ResponseEntity<ProductResponse> getAllProducts() {
        ProductResponse response = productService.getAllProducts();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Get products by category
    @GetMapping("/public/categories/{categoryId}/products")
    public ResponseEntity<ProductResponse> getProductsByCategory(@PathVariable Long categoryId) {
        ProductResponse response = productService.getProductsByCategory(categoryId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Search products by keyword
    @GetMapping("/public/products/search")
    public ResponseEntity<ProductResponse> searchProducts(@RequestParam String keyword) {
        ProductResponse response = productService.searchProductByKeyword(keyword);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Update product
    @PutMapping("/admin/products/{productId}")
    public ResponseEntity<ProductDTO> updateProduct(@RequestBody ProductDTO productDTO,
                                                    @PathVariable Long productId) {
        ProductDTO updatedProduct = productService.updateProduct(productId, productDTO);
        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
    }

//    // Delete product
//    @DeleteMapping("/admin/products/{productId}")
//    public ResponseEntity<ProductDTO> deleteProduct(@PathVariable Long productId) {
//        ProductDTO deletedProduct = productService.deleteProduct(productId);
//        return new ResponseEntity<>(deletedProduct, HttpStatus.OK);
//		
//    }
    
    @PutMapping("/products/{productId}/image")
    public ResponseEntity<ProductDTO> updateProductImage(
            @PathVariable Long productId,
            @RequestParam("Image") MultipartFile imageFile) {
        
        ProductDTO updatedProduct = productService.updateProductImage(productId, imageFile);
        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
    }

    
}
