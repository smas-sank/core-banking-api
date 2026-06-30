package com.muhammed.banking.core_banking_api.services;

import com.muhammed.banking.core_banking_api.entities.Account;
import com.muhammed.banking.core_banking_api.entities.User;
import com.muhammed.banking.core_banking_api.repositories.AccountRepository;
import com.muhammed.banking.core_banking_api.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

// @Service tells Spring Boot that this class contains our core business logic
@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private UserRepository userRepository;

    public Account createAccount(Long userId, String accountType, BigDecimal initialDeposit) {
        // 1. Find the user from the DB (throw an error if they don't exist)
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        // 2. Create a brand new Account entity
        Account account = new Account();

        // Magically generate a random 12-digit account number string
        String randomAccountNumber = UUID.randomUUID().toString().replaceAll("[^0-9]", "");
        if (randomAccountNumber.length() < 12) {
            randomAccountNumber = (randomAccountNumber + "123456789012").substring(0, 12);
        } else {
            randomAccountNumber = randomAccountNumber.substring(0, 12);
        }

        account.setAccountNumber(randomAccountNumber);
        account.setAccountType(accountType.toUpperCase());
        account.setBalance(initialDeposit);

        // 3. Connect the account to our user entity (The Foreign Key relationship!)
        account.setUser(user);

        // 4. Save it to the MySQL accounts table
        return accountRepository.save(account);
    }
}