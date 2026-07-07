package com.muhammed.banking.core_banking_api.utils;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

// @Component lets Spring Boot automatically inject this class wherever we need it
@Component
public class JwtUtil {

    // 1. Generate a mathematically secure secret key
    private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // 2. Set the token to expire in 10 hours
    private final long EXPIRATION_TIME = 1000 * 60 * 60 * 10;

    // 3. The method to create the JWT string
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username) // The payload (who this token belongs to)
                .setIssuedAt(new Date()) // When it was created
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // When it dies
                .signWith(key) // Sign it with our secret key
                .compact();
    }

    // 4. Extract username from the token
    public String extractUsername(String token) {
        return io.jsonwebtoken.Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    // 5. Validate if the token belongs to the user and isn't expired
    public boolean validateToken(String token, String username) {
        final String extractedUsername = extractUsername(token);
        return (extractedUsername.equals(username) && !isTokenExpired(token));
    }

    private boolean isTokenExpired(String token) {
        java.util.Date expiration = io.jsonwebtoken.Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
        return expiration.before(new java.util.Date());
    }
}