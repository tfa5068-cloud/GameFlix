package com.gameflix;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // LOGIC FOR REGISTRATION
    public String registerUser(String username, String password) {
        // 1. Check if username already exists
        if (userRepository.findByUsername(username).isPresent()) {
            return "Username already exists";
        }

        // 2. Hash the password
        String encodedPassword = passwordEncoder.encode(password);

        // 3. Save to database
        User newUser = new User(username, encodedPassword);
        userRepository.save(newUser);

        return "User registered successfully";
    }

    // LOGIC FOR LOGIN
    public boolean loginUser(String username, String rawPassword) {
        // 1. Find user by username
        Optional<User> userOptional = userRepository.findByUsername(username);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            // 2. Compare the raw password (input) with the hashed password (database)
            return passwordEncoder.matches(rawPassword, user.getPassword());
        }

        // User not found
        return false;
    }
}