package com.SpringBoot.WithDocker.controller;

import com.SpringBoot.WithDocker.dto.ProductRequest;
import com.SpringBoot.WithDocker.model.Product;
import com.SpringBoot.WithDocker.service.ProductServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductServiceImpl productService;

    // Create / Add new Product:
    @PostMapping
    public ResponseEntity<Product> addProduct(@Valid @RequestBody ProductRequest request){
        return ResponseEntity.status(201).body(productService.createProduct(request));
    }


    // Get Product By ID:
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id){
        return ResponseEntity.ok(productService.getById(id));
    }


    // Get List of All Products:
    @GetMapping
    public ResponseEntity<List<Product>> getAllList(){
        return ResponseEntity.of(Optional.ofNullable(productService.getAllProducts()));
    }


    // Update Product By ID:
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProductById(@PathVariable Long id, @Valid @RequestBody ProductRequest request){
        return ResponseEntity.ok(productService.updateProduct(id, request));
    }


    // Delete Product By ID:
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductById(@PathVariable Long id){
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }


    // Custom API : Search By Name:
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProByName(@RequestParam String name){
        return ResponseEntity.ok(productService.searchByName(name));
    }


    // Custom API : Get Low-Stock
    @GetMapping("/low-stock")
    public ResponseEntity<List<Product>> lowStock(@RequestParam(defaultValue = "5") int threshold){
        return ResponseEntity.ok(productService.lowStock(threshold));
    }


    // Custom API : Update Stock
    @GetMapping("/{id}/stock")
    public ResponseEntity<Product> updateStock(@PathVariable Long id, @RequestParam int delta){
        return ResponseEntity.ok(productService.updateStock(id,delta));
    }


}
