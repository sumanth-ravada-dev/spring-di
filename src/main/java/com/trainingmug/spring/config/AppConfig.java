package com.trainingmug.spring.config;

import com.trainingmug.spring.controller.ProductController;
import com.trainingmug.spring.repository.ProductRepository;
import com.trainingmug.spring.service.ProductService;
import com.trainingmug.spring.service.ProductServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;

@Configuration //equivalent to beans.xml
@ComponentScan(basePackages = "com.trainingmug.spring")
public class AppConfig {

//    @Bean(name = "productRepository",initMethod = "setUp",destroyMethod = "tearDown")
//    public ProductRepository getProductRepository(){
//        return new ProductRepository(new ArrayList<>());
//    }
//    @Bean(name = "producService")
//    public ProductServiceImpl getProductService(){
//        return new ProductServiceImpl(getProductRepository());
//    }
//    @Bean(name = "productController")
//    public ProductController getProductController(){
//        return new ProductController(getProductService());
//    }

}
