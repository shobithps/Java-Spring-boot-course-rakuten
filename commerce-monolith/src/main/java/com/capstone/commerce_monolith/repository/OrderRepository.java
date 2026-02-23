package com.capstone.commerce_monolith.repository;

import com.capstone.commerce_monolith.entity.Order;

import java.util.List;

public interface OrderRepository {

    Order save(Order order);

    List<Order> findByUserId(Long userId);
}
