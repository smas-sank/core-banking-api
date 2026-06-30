package com.muhammed.banking.core_banking_api.repositories;

import com.muhammed.banking.core_banking_api.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByAccountNumber(String accountNumber);
}