package com.capstone.commerce_monolith.repository;

import com.capstone.commerce_monolith.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    List<Product> findAll();

    Optional<Product> findById(Long id);

    boolean existsById(Long id);

    Product save(Product product);
}
