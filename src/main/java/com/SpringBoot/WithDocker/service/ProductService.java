package com.SpringBoot.WithDocker.service;

import com.SpringBoot.WithDocker.dto.ProductRequest;
import com.SpringBoot.WithDocker.model.Product;

import java.util.List;

public interface ProductService {

    // Create / Add new Product:
    Product createProduct(ProductRequest req);

    // Update Product:
    Product updateProduct(Long id, ProductRequest req);

    // Get Product By ID:
    Product getById(Long id);

    // Get List of All Products:
    List<Product> getAllProducts();

    // Delete Product By ID:
    void deleteProduct(Long id);

    // Search By Name:
    List<Product> searchByName(String name);

    // List of Low Stock:
    List<Product> lowStock(int threshold);

    // Update Stock:
    Product updateStock(Long id, int delta);



}
