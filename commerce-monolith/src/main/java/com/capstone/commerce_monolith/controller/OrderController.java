package com.capstone.commerce_monolith.controller;

import com.capstone.commerce_monolith.dto.CreateOrderRequest;
import com.capstone.commerce_monolith.entity.Order;
import com.capstone.commerce_monolith.repository.UserRepository;
import com.capstone.commerce_monolith.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final UserRepository userRepository;

    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestBody CreateOrderRequest request) {
        Long userId = getCurrentUserId();
        Order order = orderService.placeOrder(userId, request);
        return ResponseEntity.ok(order);
    }

    @GetMapping
    public ResponseEntity<List<Order>> getOrders() {
        Long userId = getCurrentUserId();
        return ResponseEntity.ok(orderService.getOrdersByUser(userId));
    }

    private Long getCurrentUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("User not found"))
                .getId();
    }
}
