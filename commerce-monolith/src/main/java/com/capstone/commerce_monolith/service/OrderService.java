package com.capstone.commerce_monolith.service;

import com.capstone.commerce_monolith.dto.CreateOrderRequest;
import com.capstone.commerce_monolith.entity.Order;
import com.capstone.commerce_monolith.repository.OrderRepository;
import com.capstone.commerce_monolith.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public Order placeOrder(Long userId, CreateOrderRequest request) {
        if (!productRepository.existsById(request.getProductId())) {
            throw new IllegalArgumentException("Product not found: " + request.getProductId());
        }
        Order order = Order.builder()
                .productId(request.getProductId())
                .userId(userId)
                .quantity(request.getQuantity())
                .build();
        return orderRepository.save(order);
    }

    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }
}
