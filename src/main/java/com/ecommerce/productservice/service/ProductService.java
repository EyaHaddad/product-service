package com.ecommerce.productservice.service;

import com.ecommerce.productservice.messaging.ProductMessageProducer;
import com.ecommerce.productservice.model.Product;
import com.ecommerce.productservice.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMessageProducer messageProducer;

    public ProductService(ProductRepository productRepository, ProductMessageProducer messageProducer) {
        this.productRepository = productRepository;
        this.messageProducer = messageProducer;
    }

    public Product addProduct(Product product) {
        Product savedProduct = productRepository.save(product);
        // 🔔 Notify other services via ActiveMQ
        messageProducer.sendProductMessage(savedProduct);
        return savedProduct;
    }

    public List<Product> addProducts(List<Product> products) {
        List<Product> savedProducts = productRepository.saveAll(products);
        // 🔔 Notify for each product
        savedProducts.forEach(messageProducer::sendProductMessage);
        return savedProducts;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }
}