package com.capstone.commerce_monolith.repository;

import com.capstone.commerce_monolith.entity.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryUserRepository implements UserRepository {

    private final List<User> users = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public Optional<User> findByUsername(String username) {
        return users.stream()
                .filter(u -> username.equals(u.getUsername()))
                .findFirst();
    }

    @Override
    public boolean existsByUsername(String username) {
        return users.stream().anyMatch(u -> username.equals(u.getUsername()));
    }

    @Override
    public User save(User user) {
        if (user.getId() == null) {
            user.setId(nextId.getAndIncrement());
            users.add(user);
            return user;
        }
        users.removeIf(u -> u.getId().equals(user.getId()));
        users.add(user);
        return user;
    }
}
