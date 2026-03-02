package com.tetkafka.test.repository;

import com.tetkafka.test.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
   // Optional<User> findByUsername(String username);
    Optional<User> findByUsername(String username);

    // 🔸 Find user by email
    Optional<User> findByEmail(String email);

    // 🔸 Check if username already exists
    boolean existsByUsername(String username);

    // 🔸 Check if email already exists
    boolean existsByEmail(String email);
}