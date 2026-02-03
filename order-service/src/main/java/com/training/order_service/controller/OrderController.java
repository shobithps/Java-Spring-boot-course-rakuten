package com.training.order_service.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    @Value("${server.port}")
    private String port;

    @GetMapping("/order")
    public String order(){
        return "Hello from Order" + port;
    }
}
