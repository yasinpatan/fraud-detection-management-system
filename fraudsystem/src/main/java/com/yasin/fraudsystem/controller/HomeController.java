package com.yasin.fraudsystem.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.yasin.fraudsystem.model.Transaction;
import com.yasin.fraudsystem.service.FraudService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class HomeController {

    private final FraudService fraudService;

    public HomeController(FraudService fraudService) {
        this.fraudService = fraudService;
    }

    // ✅ Home API
    @GetMapping
    public String home() {
        return "Fraud Detection System Running ✅";
    }

    // ✅ Fraud Check API
    @PostMapping("/check")
    public Object checkFraud(
            @Valid @RequestBody Transaction transaction,
            BindingResult result) {

        // Validation Errors
        if (result.hasErrors()) {

            Map<String, String> errors = new HashMap<>();

            result.getFieldErrors().forEach(error ->
                    errors.put(error.getField(),
                            error.getDefaultMessage())
            );

            return errors;
        }

        return fraudService.checkFraud(transaction);
    }

    // ✅ Get All Transactions
    @GetMapping("/transactions")
    public List<Transaction> getAllTransactions() {
        return fraudService.getAllTransactions();
    }

    // ✅ Get Transaction By ID
    @GetMapping("/transaction/{id}")
    public Transaction getTransactionById(
            @PathVariable Long id) {

        return fraudService.getTransactionById(id);
    }

    // ✅ Delete Transaction
    @DeleteMapping("/transaction/{id}")
    public String deleteTransaction(
            @PathVariable Long id) {

        fraudService.deleteTransaction(id);

        return "Transaction Deleted Successfully ✅";
    }

    // ✅ Update Transaction
    @PutMapping("/transaction/{id}")
    public Transaction updateTransaction(
            @PathVariable Long id,
            @RequestBody Transaction transaction) {

        return fraudService.updateTransaction(id, transaction);
    }
}