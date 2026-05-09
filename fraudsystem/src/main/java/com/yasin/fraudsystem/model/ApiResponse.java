package com.yasin.fraudsystem.model;

public class ApiResponse {

    private String status;
    private String message;
    private String transactionId;
    private String username;
    private double amount;

    public ApiResponse(String status, String message, String transactionId, String username, double amount) {
        this.status = status;
        this.message = message;
        this.transactionId = transactionId;
        this.username = username;
        this.amount = amount;
    }

    // Getters
    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public String getTransactionId() { return transactionId; }
    public String getUsername() { return username; }
    public double getAmount() { return amount; }
}