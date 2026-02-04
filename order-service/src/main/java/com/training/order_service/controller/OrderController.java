package com.training.order_service.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.training.order_service.client.ProductClient;

@RestController
public class OrderController {

    private final ProductClient productClient; 

    public OrderController(ProductClient productClient){ 
        this.productClient = productClient; 
    }

    @GetMapping("/orders") 
        public String orders() { 
        String productResponse = productClient.getProducts(); 
        return "Order Service received → " + productResponse; 
    }
}
