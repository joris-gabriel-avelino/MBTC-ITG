package com.example.metrobank.dto;

public class CreateAccountResponse extends ApiResponse {

    private Long customerNumber;

    public CreateAccountResponse(Long customerNumber) {
        super(201, "Customer account created");
        this.customerNumber = customerNumber;
    }

    public Long getCustomerNumber() { return customerNumber; }
}