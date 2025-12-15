package com.gameflix;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserServiceTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void cleanup() {
        // Clean DB before each test so tests don't affect each other
        userRepository.deleteAll();
    }

    // ✅ Required-style test (like "getAllMovies should return list")
    @Test
    void registerUser_ShouldSaveUserAndReturnSuccessMessage() {
        String result = userService.registerUser("testuser", "password123");

        Assertions.assertEquals("User registered successfully", result);
        Assertions.assertTrue(userRepository.findByUsername("testuser").isPresent());
    }

    // ✅ Additional Test #1: duplicate username logic
    @Test
    void registerUser_DuplicateUsername_ShouldReturnUsernameAlreadyExists() {
        userService.registerUser("testuser", "password123");

        String result = userService.registerUser("testuser", "anotherPass");

        Assertions.assertEquals("Username already exists", result);
    }

    // ✅ Additional Test #2: login logic (correct vs wrong password)
    @Test
    void loginUser_CorrectPasswordShouldReturnTrue_WrongPasswordShouldReturnFalse() {
        userService.registerUser("testuser", "password123");

        boolean ok = userService.loginUser("testuser", "password123");
        boolean bad = userService.loginUser("testuser", "wrongpass");

        Assertions.assertTrue(ok);
        Assertions.assertFalse(bad);
    }
}
