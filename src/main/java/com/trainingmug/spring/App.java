package com.trainingmug.spring;

import com.trainingmug.spring.config.AppConfig;
import com.trainingmug.spring.controller.ProductController;
import com.trainingmug.spring.model.Product;
import com.trainingmug.spring.repository.ProductRepository;
import com.trainingmug.spring.repository.TestRepository;
import com.trainingmug.spring.service.ProductService;
import com.trainingmug.spring.service.ProductServiceImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.ArrayList;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//        List<Product> products=new ArrayList<>();
//        ProductRepository productRepository=new ProductRepository(products);
//        ProductService productService=new ProductServiceImpl(productRepository);
//        ProductController productController=new ProductController(productService);

        ConfigurableApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
        //Eagerly load the bean
       ProductRepository productRepository= context.getBean("productRepository",ProductRepository.class);
        System.out.println(productRepository.getAll().size());
        com.trainingmug.spring.model.Product product =Product.builder().
                id(111).
                name("Product 1").
                price(100).
                build();
//        productRepository.save(product);
//        System.out.println(productRepository.getAll().size());
        com.trainingmug.spring.controller.ProductController productController =context.getBean("productController",ProductController.class);
        System.out.println(productController);
        System.out.println(productController.save(product));
        ProductController productController2=context.getBean("productController",ProductController.class);
        System.out.println(productController2);

        context.close();

        ConfigurableApplicationContext context3=new AnnotationConfigApplicationContext(AppConfig.class);
        ProductController productController3=context3.getBean("productController",ProductController.class);
        System.out.println(productController3.save(product));

        TestRepository testRepository=context3.getBean(TestRepository.class);
        System.out.println(testRepository);
        context3.close();
    }
}
