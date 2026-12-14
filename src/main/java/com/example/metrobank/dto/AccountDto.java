package com.example.metrobank.dto;

import java.math.BigDecimal;

public class AccountDto {

    private Long accountNumber;
    private String accountType;
    private BigDecimal availableBalance;

    public AccountDto(Long accountNumber, String accountType, BigDecimal availableBalance) {
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.availableBalance = availableBalance;
    }

    public Long getAccountNumber() { return accountNumber; }
    public String getAccountType() { return accountType; }
    public BigDecimal getAvailableBalance() { return availableBalance; }
}