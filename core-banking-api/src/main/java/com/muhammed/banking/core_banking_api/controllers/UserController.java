package com.muhammed.banking.core_banking_api.controllers;

import com.muhammed.banking.core_banking_api.entities.User;
import com.muhammed.banking.core_banking_api.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users") // Base route for this controller
public class UserController {

    // @Autowired tells Spring: "Give me the UserRepository so I can talk to the database"
    @Autowired
    private UserRepository userRepository;

    // @PostMapping maps to a POST request (like app.post('/register') in Express)
    // @RequestBody takes the incoming JSON and turns it into a Java User object
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User newUser) {

        // 1. Check if the email is already taken
        if (userRepository.findByEmail(newUser.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Error: Email is already in use!");
        }

        // 2. Check if the username is already taken
        if (userRepository.findByUsername(newUser.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Error: Username is already taken!");
        }

        // 3. Save the new user to the database (Equivalent to await User.create(newUser))
        userRepository.save(newUser);

        // 4. Return success
        return ResponseEntity.ok("User registered successfully!");
    }
}