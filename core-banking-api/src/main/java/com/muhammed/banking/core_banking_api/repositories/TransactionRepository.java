package com.muhammed.banking.core_banking_api.repositories;

import com.muhammed.banking.core_banking_api.entities.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    // Find all transactions involving a specific account (either sending or receiving)
    List<Transaction> findBySourceAccountIdOrDestinationAccountId(Long sourceId, Long destId);
}