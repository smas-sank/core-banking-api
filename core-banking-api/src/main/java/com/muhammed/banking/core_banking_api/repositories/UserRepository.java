package com.muhammed.banking.core_banking_api.repositories;

import com.muhammed.banking.core_banking_api.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// JpaRepository takes two types: <The Entity it manages, The type of the Primary Key>
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring Boot magically writes the SQL to find a user by their email just by reading this method name!
    Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);
}