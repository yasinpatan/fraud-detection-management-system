package com.yasin.fraudsystem.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.yasin.fraudsystem.model.Transaction;
import com.yasin.fraudsystem.repository.TransactionRepository;

@Service
public class FraudService {

    private final TransactionRepository repo;

    public FraudService(TransactionRepository repo) {
        this.repo = repo;
    }

    // ✅ Fraud Check
    public Map<String, Object> checkFraud(Transaction transaction) {

        repo.save(transaction);

        Map<String, Object> response = new HashMap<>();

        response.put("transactionId", transaction.getTransactionId());
        response.put("username", transaction.getUsername());
        response.put("amount", transaction.getAmount());

        if (transaction.getAmount() > 10000) {
            response.put("status", "FRAUD ❌");
            response.put("message", "High amount detected");
        } else {
            response.put("status", "VALID ✅");
            response.put("message", "Transaction is safe");
        }

        return response;
    }

    // ✅ Get All Transactions
    public List<Transaction> getAllTransactions() {
        return repo.findAll();
    }

    // ✅ Get Transaction By ID
    public Transaction getTransactionById(Long id) {

        return repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Transaction not found"));
    }

    // ✅ Delete Transaction
    public void deleteTransaction(Long id) {

        repo.deleteById(id);
    }

    // ✅ Update Transaction
    public Transaction updateTransaction(
            Long id,
            Transaction updatedTransaction) {

        Transaction existing =
                repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Transaction not found"));

        existing.setTransactionId(
                updatedTransaction.getTransactionId());

        existing.setUsername(
                updatedTransaction.getUsername());

        existing.setAmount(
                updatedTransaction.getAmount());

        return repo.save(existing);
    }
}