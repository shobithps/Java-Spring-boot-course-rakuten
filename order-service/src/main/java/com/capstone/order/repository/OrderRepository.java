package com.capstone.order.repository;

import com.capstone.order.entity.Order;

import java.util.List;

public interface OrderRepository {

    Order save(Order order);

    List<Order> findByUserId(Long userId);
}
