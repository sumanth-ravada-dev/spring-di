package com.trainingmug.spring.controller;

import com.trainingmug.spring.model.Product;
import com.trainingmug.spring.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

@Controller
@Lazy
public class ProductController {
    private ProductService productService;

    @Autowired
    public ProductController(ProductService productService){
        this.productService=productService;
    }
    public Product save(Product product){
        return productService.save(product);
    }
}
