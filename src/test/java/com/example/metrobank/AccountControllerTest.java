package com.example.metrobank;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private ObjectNode reqBody(String accountType) {
        ObjectNode body = objectMapper.createObjectNode();
        body.put("customerName", "Test");
        body.put("customerMobile", "09081234567");
        body.put("customerEmail", "test12345@gmail.com");
        body.put("address1", "test");
        body.put("address2", "test");
        body.put("accountType", accountType);
        return body;
    }

    private String createCustomer(String accountType) throws Exception {
        String json = mockMvc.perform(post("/api/v1/account")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(reqBody(accountType).toString()))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return objectMapper.readTree(json).get("customerNumber").asText();
    }

    @Test
    void createAccountSuccess() throws Exception {
        mockMvc.perform(post("/api/v1/account")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(reqBody("S").toString()))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.customerNumber").exists())
                .andExpect(jsonPath("$.transactionStatusCode").value(201))
                .andExpect(jsonPath("$.transactionStatusDescription").value("Customer account created"));
    }

    @Test
    void createAccountMissingEmail() throws Exception {
        ObjectNode body = reqBody("S");
        body.remove("customerEmail");

        mockMvc.perform(post("/api/v1/account")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body.toString()))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.transactionStatusCode").value(400))
                .andExpect(jsonPath("$.transactionStatusDescription").value("Email is required field"));
    }

    @Test
    void createAccountInvalidEmail() throws Exception {
        ObjectNode body = reqBody("S");
        body.put("customerEmail", "not-an-email");

        mockMvc.perform(post("/api/v1/account")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body.toString()))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.transactionStatusDescription").value("Email format is invalid"));
    }

    @Test
    void createAccountInvalidAccountType() throws Exception {
        mockMvc.perform(post("/api/v1/account")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(reqBody("X").toString()))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.transactionStatusCode").value(400));
    }

    @Test
    void inquiryInvalidCustomer() throws Exception {
        mockMvc.perform(get("/api/v1/account/99999999"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.transactionStatusCode").value(401))
                .andExpect(jsonPath("$.transactionStatusDescription").value("Customer not found"));
    }

    @Test
    void inquirySavingsCustomer() throws Exception {
        String customerNumber = createCustomer("S");

        mockMvc.perform(get("/api/v1/account/" + customerNumber))
                .andExpect(status().isFound())
                .andExpect(jsonPath("$.customerName").value("Test"))
                .andExpect(jsonPath("$.savings[0].accountType").value("Savings"))
                .andExpect(jsonPath("$.checking").isEmpty());
    }

    @Test
    void inquiryCheckingCustomer() throws Exception {
        String customerNumber = createCustomer("C");

        mockMvc.perform(get("/api/v1/account/" + customerNumber))
                .andExpect(status().isFound())
                .andExpect(jsonPath("$.checking[0].accountType").value("Checking"))
                .andExpect(jsonPath("$.savings").isEmpty());
    }
}