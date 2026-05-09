package com.yasin.fraudsystem.dto;

public class FraudResponse {

    private String status;
    private String message;

    // Constructor
    public FraudResponse(String status, String message) {
        this.status = status;
        this.message = message;
    }

    // Getters
    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}