package com.muhammed.banking.core_banking_api.services;

import com.muhammed.banking.core_banking_api.entities.Account;
import com.muhammed.banking.core_banking_api.entities.Transaction;
import com.muhammed.banking.core_banking_api.repositories.AccountRepository;
import com.muhammed.banking.core_banking_api.repositories.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class TransactionService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    // @Transactional is the most important annotation in banking.
    // It ensures all database operations inside this method succeed together, or fail together.
    @Transactional
    public Transaction transferFunds(Long sourceAccountId, Long destinationAccountId, BigDecimal amount) {

        // 1. Fetch both accounts
        Account sourceAccount = accountRepository.findById(sourceAccountId)
                .orElseThrow(() -> new RuntimeException("Source account not found!"));

        Account destinationAccount = accountRepository.findById(destinationAccountId)
                .orElseThrow(() -> new RuntimeException("Destination account not found!"));

        // 2. Validate sufficient funds
        if (sourceAccount.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds for this transfer!");
        }

        // 3. Perform the math
        sourceAccount.setBalance(sourceAccount.getBalance().subtract(amount));
        destinationAccount.setBalance(destinationAccount.getBalance().add(amount));

        // 4. Save the updated balances to the accounts table
        accountRepository.save(sourceAccount);
        accountRepository.save(destinationAccount);

        // 5. Create a record in our Transaction Ledger
        Transaction transaction = new Transaction();
        transaction.setSourceAccountId(sourceAccountId);
        transaction.setDestinationAccountId(destinationAccountId);
        transaction.setAmount(amount);
        transaction.setTransactionType("TRANSFER");

        return transactionRepository.save(transaction);
    }
}