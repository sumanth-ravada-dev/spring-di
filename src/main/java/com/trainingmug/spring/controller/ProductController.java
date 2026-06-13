package com.trainingmug.spring.controller;

import com.trainingmug.spring.model.Product;
import com.trainingmug.spring.service.ProductService;

public class ProductController {
    private ProductService productService;

    public ProductController(ProductService productService){
        this.productService=productService;
    }
    public Product save(Product product){
        return productService.save(product);
    }
}
