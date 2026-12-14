package com.example.metrobank.service;

import com.example.metrobank.dto.AccountDto;
import com.example.metrobank.dto.CreateAccountRequest;
import com.example.metrobank.dto.CustomerInquiryResponse;
import com.example.metrobank.entity.Account;
import com.example.metrobank.entity.AccountType;
import com.example.metrobank.entity.Customer;
import com.example.metrobank.exception.CustomerNotFoundException;
import com.example.metrobank.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {

    private final CustomerRepository customerRepository;

    public AccountService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional
    public Long createAccount(CreateAccountRequest request) {
        Customer customer = new Customer();
        customer.setCustomerName(request.getCustomerName());
        customer.setCustomerMobile(request.getCustomerMobile());
        customer.setCustomerEmail(request.getCustomerEmail());
        customer.setAddress1(request.getAddress1());
        customer.setAddress2(request.getAddress2());

        Account account = new Account();
        account.setAccountType(request.getAccountType());
        customer.addAccount(account);

        return customerRepository.save(customer).getCustomerNumber();
    }

    @Transactional(readOnly = true)
    public CustomerInquiryResponse findCustomer(Long customerNumber) {
        Customer customer = customerRepository.findById(customerNumber)
                .orElseThrow(CustomerNotFoundException::new);

        CustomerInquiryResponse response = new CustomerInquiryResponse();
        response.setCustomerNumber(String.valueOf(customer.getCustomerNumber()));
        response.setCustomerName(customer.getCustomerName());
        response.setCustomerMobile(customer.getCustomerMobile());
        response.setCustomerEmail(customer.getCustomerEmail());
        response.setAddress1(customer.getAddress1());
        response.setAddress2(customer.getAddress2());

        for (Account account : customer.getAccounts()) {
            AccountDto dto = new AccountDto(account.getAccountNumber(),
                    account.getAccountType().getDescription(),
                    account.getAvailableBalance());
            if (account.getAccountType() == AccountType.SAVINGS) {
                response.getSavings().add(dto);
            } else {
                response.getChecking().add(dto);
            }
        }
        return response;
    }
}