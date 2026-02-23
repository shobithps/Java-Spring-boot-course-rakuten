package com.capstone.commerce_monolith.repository;

import com.capstone.commerce_monolith.entity.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryOrderRepository implements OrderRepository {

    private final List<Order> orders = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public Order save(Order order) {
        if (order.getId() == null) {
            order.setId(nextId.getAndIncrement());
            orders.add(order);
            return order;
        }
        orders.removeIf(o -> o.getId().equals(order.getId()));
        orders.add(order);
        return order;
    }

    @Override
    public List<Order> findByUserId(Long userId) {
        return orders.stream()
                .filter(o -> userId.equals(o.getUserId()))
                .toList();
    }
}
