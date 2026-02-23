package com.capstone.commerce_monolith.repository;

import com.capstone.commerce_monolith.entity.User;

import java.util.Optional;

public interface UserRepository {

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    User save(User user);
}
