package com.muhammed.banking.core_banking_api.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

// @Entity tells Spring: "This class represents a table in the database"
@Entity
// @Table lets us name the table specifically (otherwise it defaults to 'user')
@Table(name = "users")
public class User {

    // @Id makes this the Primary Key (like _id in MongoDB)
    @Id
    // @GeneratedValue tells MySQL to auto-increment this ID (1, 2, 3...)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // @Column enforces database rules (like required: true in Mongoose)
    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    // This runs right before the user is saved to the DB (like a Mongoose 'pre-save' hook)
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // --- Getters and Setters ---
    // (In Java, variables are 'private', so we need methods to read/write them)

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}