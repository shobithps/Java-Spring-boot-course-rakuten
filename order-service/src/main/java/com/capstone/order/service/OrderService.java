package com.capstone.order.service;

import com.capstone.order.client.ProductClient;
import com.capstone.order.dto.CreateOrderRequest;
import com.capstone.order.entity.Order;
import com.capstone.order.event.OrderCreatedEvent;
import com.capstone.order.repository.OrderRepository;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private static final String ORDER_EVENTS_TOPIC = "order-events";

    private final OrderRepository orderRepository;
    private final ProductClient productClient;
    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

    public Order placeOrder(Long userId, CreateOrderRequest request) {
        try {
            productClient.getProductById(request.getProductId());
        } catch (FeignException.NotFound e) {
            throw new IllegalArgumentException("Product not found: " + request.getProductId());
        }
        Order order = Order.builder()
                .productId(request.getProductId())
                .userId(userId)
                .quantity(request.getQuantity())
                .build();
        order = orderRepository.save(order);

        OrderCreatedEvent event = new OrderCreatedEvent(
                order.getId(),
                order.getProductId(),
                order.getUserId(),
                order.getQuantity()
        );
        kafkaTemplate.send(ORDER_EVENTS_TOPIC, event);

        return order;
    }

    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }
}
