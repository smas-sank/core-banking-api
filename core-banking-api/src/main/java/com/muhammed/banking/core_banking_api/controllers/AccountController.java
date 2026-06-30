package com.muhammed.banking.core_banking_api.controllers;

import com.muhammed.banking.core_banking_api.entities.Account;
import com.muhammed.banking.core_banking_api.services.AccountService;
import com.muhammed.banking.core_banking_api.services.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {

    // We inject the Service here, NOT the repository!
    @Autowired
    private AccountService accountService;
    @Autowired
    private TransactionService transactionService;

    @PostMapping("/create")
    public ResponseEntity<Account> createAccount(@RequestBody Map<String, Object> requestData) {

        // Extract parameters from the JSON request map
        Long userId = Long.valueOf(requestData.get("userId").toString());
        String accountType = requestData.get("accountType").toString();
        BigDecimal initialDeposit = new BigDecimal(requestData.get("initialDeposit").toString());

        // Hand the data off to our service layer
        Account createdAccount = accountService.createAccount(userId, accountType, initialDeposit);

        return ResponseEntity.ok(createdAccount);
    }
    @PostMapping("/transfer")
    public ResponseEntity<String> transferFunds(@RequestBody Map<String, Object> requestData) {

        Long sourceAccountId = Long.valueOf(requestData.get("sourceAccountId").toString());
        Long destAccountId = Long.valueOf(requestData.get("destinationAccountId").toString());
        BigDecimal amount = new BigDecimal(requestData.get("amount").toString());

        transactionService.transferFunds(sourceAccountId, destAccountId, amount);

        return ResponseEntity.ok("Transfer successful!");
    }
}