package com.yasin.fraudsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yasin.fraudsystem.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}