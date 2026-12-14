package com.example.metrobank.dto;

import java.util.ArrayList;
import java.util.List;

public class CustomerInquiryResponse extends ApiResponse {

    private String customerNumber;
    private String customerName;
    private String customerMobile;
    private String customerEmail;
    private String address1;
    private String address2;
    private List<AccountDto> savings = new ArrayList<>();
    private List<AccountDto> checking = new ArrayList<>();

    public CustomerInquiryResponse() {
        super(302, "Customer Account found");
    }

    public String getCustomerNumber() { return customerNumber; }
    public void setCustomerNumber(String customerNumber) { this.customerNumber = customerNumber; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerMobile() { return customerMobile; }
    public void setCustomerMobile(String customerMobile) { this.customerMobile = customerMobile; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public String getAddress1() { return address1; }
    public void setAddress1(String address1) { this.address1 = address1; }

    public String getAddress2() { return address2; }
    public void setAddress2(String address2) { this.address2 = address2; }

    public List<AccountDto> getSavings() { return savings; }
    public List<AccountDto> getChecking() { return checking; }
}