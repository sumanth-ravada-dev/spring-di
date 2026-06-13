package com.trainingmug.spring.repository;

import com.trainingmug.spring.model.Product;

import java.util.List;

public class ProductRepository {

    private List<Product> address;

    public ProductRepository(List<Product> address) {
        this.address = address;
    }
    public Product save(Product product){
        this.address.add(product);
        return product;
    }
    public List<Product> getAll(){
        return this.address;
    }
}
