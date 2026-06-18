package com.trainingmug.spring.repository;

import com.sun.jdi.connect.spi.Connection;
import com.trainingmug.spring.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Repository;


import java.util.List;
@Repository
@Scope("prototype")
public class ProductRepository {

    private List<Product> address;
    //Connection connection=null;

    @Autowired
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
    public void setUp(){
       // connection=new Connection();
        System.out.println("Setting up some resources ");
    }
    public void tearDown(){
        System.out.println("tearing down some resources ");
       // connection=null;
    }
}
