package com.example.metrobank.dto;

public class ApiResponse {

    private int transactionStatusCode;
    private String transactionStatusDescription;

    public ApiResponse(int transactionStatusCode, String transactionStatusDescription) {
        this.transactionStatusCode = transactionStatusCode;
        this.transactionStatusDescription = transactionStatusDescription;
    }

    public int getTransactionStatusCode() { return transactionStatusCode; }
    public String getTransactionStatusDescription() { return transactionStatusDescription; }
}