package com.training.product_service.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController 
public class ProductController { 

    @Value("${server.port}") 
    private String port; 
    
    @GetMapping("/products") 
    public String products(){ 
        return "Products served from Product Service running on port: " + port; 
    } 
}