package com.capstone.product.consumer;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(OrderEventConsumer.class);
    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "order-events", groupId = "product-service-group")
    public void consume(String message) {
        try {
            JsonNode node = objectMapper.readTree(message);
            Long productId = node.has("productId") ? node.get("productId").asLong() : null;
            log.info("Order received for product {}", productId != null ? productId : "X");
        } catch (Exception e) {
            log.info("Order received for product X");
        }
    }
}
