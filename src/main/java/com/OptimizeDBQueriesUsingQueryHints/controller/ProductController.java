package com.OptimizeDBQueriesUsingQueryHints.controller;

import com.OptimizeDBQueriesUsingQueryHints.entity.Product;
import com.OptimizeDBQueriesUsingQueryHints.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductRepository productRepository;

    @GetMapping("/products")
    public List<Product> getProducts(){
        List<Product> products = productRepository.findAll();
        System.out.println("product size :: "+ products);
        return products;
    }

    @GetMapping("/products/{price}")
    public List<Product> getProductsByPrice(@PathVariable("price") double price){
        List<Product> products = productRepository.findByPriceGreaterThan(price);
        System.out.println("product size :: "+ products);
        return products;
    }



}
