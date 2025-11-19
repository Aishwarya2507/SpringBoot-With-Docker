package com.SpringBoot.WithDocker.service;

import com.SpringBoot.WithDocker.dto.ProductRequest;
import com.SpringBoot.WithDocker.exception.ResourceNotFoundException;
import com.SpringBoot.WithDocker.model.Product;
import com.SpringBoot.WithDocker.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ProductServiceImpl implements ProductService{

    @Autowired
    private ProductRepository productRepository;

    private void mapRequestToEntity(ProductRequest req, Product p){
        p.setName(req.getName());
        p.setDescription(req.getDescription());
        p.setPrice(req.getPrice());
        p.setStock(req.getStock());
    }
    // is used to convert data coming from API (DTO) into the actual Entity object
    // before saving/updating it in the database.

    // Create / Add new Product:
    @Override
    public Product createProduct(ProductRequest req) {
        Product product = new Product();
        mapRequestToEntity(req, product);
        return productRepository.save(product);
    }

    // Update Product:
    @Override
    public Product updateProduct(Long id, ProductRequest req) {
        Product p = productRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Product not found"));
        mapRequestToEntity(req, p);
        return productRepository.save(p);
    }

    // Get Product By ID:
    @Override
    public Product getById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

    // Get List of All Products:
    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Delete Product By ID:
    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // Search By Name:
    @Override
    public List<Product> searchByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    // List of Low Stock:
    @Override
    public List<Product> lowStock(int threshold) {
        return productRepository.findByStockLessThan(threshold);
    }

    // Update Stock:
    @Override
    public Product updateStock(Long id, int delta) {
        Product p = productRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Product not found"));
        p.setStock(Math.max(0, p.getStock() + delta ));
        return productRepository.save(p);
    }

}
