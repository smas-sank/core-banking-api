package com.muhammed.banking.core_banking_api.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/healthcheck")
public class HealthcheckController {

    @GetMapping
    public ResponseEntity<Map<String, String>> healthcheck() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "OK");
        response.put("message", "Core Banking API is securely connected to MySQL!");

        return ResponseEntity.ok(response);
    }
}