package com.example.metrobank.controller;

import com.example.metrobank.dto.CreateAccountRequest;
import com.example.metrobank.dto.CreateAccountResponse;
import com.example.metrobank.dto.CustomerInquiryResponse;
import com.example.metrobank.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1/account")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<CreateAccountResponse> create(@Valid @RequestBody CreateAccountRequest request) {
        Long customerNumber = accountService.createAccount(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new CreateAccountResponse(customerNumber));
    }

    @GetMapping("/{customerNumber}")
    public ResponseEntity<CustomerInquiryResponse> inquire(@PathVariable Long customerNumber) {
        return ResponseEntity.status(HttpStatus.FOUND)
                .body(accountService.findCustomer(customerNumber));
    }
}