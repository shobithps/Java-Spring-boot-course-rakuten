package com.capstone.product.repository;

import com.capstone.product.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    List<Product> findAll();

    Optional<Product> findById(Long id);

    boolean existsById(Long id);

    Product save(Product product);
}
