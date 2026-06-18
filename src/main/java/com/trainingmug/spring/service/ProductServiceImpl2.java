package com.trainingmug.spring.service;

import com.trainingmug.spring.model.Product;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class ProductServiceImpl2 implements ProductService{

    @Override
    public Product save(Product product) {
        return null;
    }
}
