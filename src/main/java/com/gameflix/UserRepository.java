package com.gameflix;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// This interface handles the connection to the Database
public interface UserRepository extends JpaRepository<User, Long> {
    // Custom method to find a user by their username
    Optional<User> findByUsername(String username);
}