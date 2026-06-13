package com.trainingmug.spring.service;

import com.trainingmug.spring.model.Product;
import com.trainingmug.spring.repository.ProductRepository;

public class ProductServiceImpl implements ProductService{

    private ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product save(Product product) {
        return productRepository.save(product);
    }
}
