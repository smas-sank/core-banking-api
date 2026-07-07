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
    @Autowired
    private com.muhammed.banking.core_banking_api.utils.JwtUtil jwtUtil;
    @Autowired
    private org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

    // @Autowired tells Spring: "Give me the UserRepository so I can talk to the database"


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

// Hash the plain-text password before saving to the database
        newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));
        // 3. Save the new user to the database (Equivalent to await User.create(newUser))
        userRepository.save(newUser);

        // 4. Return success
        return ResponseEntity.ok("User registered successfully!");
    }
    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody java.util.Map<String, String> loginData) {

        String email = loginData.get("email");
        String rawPassword = loginData.get("password");

        // 1. Find the user in the database by their email
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        // 2. Compare the raw password from Postman to the BCrypt hash in the database
        if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
            return ResponseEntity.status(401).body("Invalid Credentials!");
        }

        // 3. If they match, generate the JWT!
        String token = jwtUtil.generateToken(user.getUsername());

        // 4. Return the token to the client
        return ResponseEntity.ok(token);
    }
}