package com.example.otp.service;

import com.example.otp.model.Product;
import com.example.otp.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Method to add a product
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // Method to get a list of all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Method to get a product by ID
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // Method to update a product
    public Product updateProduct(Long id, Product productDetails) {
        Product product = new Product();
        
        product.setName(productDetails.getName());
        product.setDescription(productDetails.getDescription());
        product.setPrice(productDetails.getPrice());
        product.setStock(productDetails.getStock());
        return productRepository.save(product);
    }

    // Method to delete a product
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // Method to check the stock of a product
    public Integer checkStock(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        return product.getStock();
    }
}