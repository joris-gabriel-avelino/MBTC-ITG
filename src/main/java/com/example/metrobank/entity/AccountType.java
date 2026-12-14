package com.example.metrobank.entity;
import com.fasterxml.jackson.annotation.JsonCreator;

public enum AccountType {
    SAVINGS("S", "Savings"),
    CHECKING("C", "Checking");

    private final String code;
    private final String desc;

    AccountType(String code, String description) {
        this.code = code;
        this.desc = description;
    }

    public String getDescription() {
        return desc;
    }

    @JsonCreator
    public static AccountType fromCode(String code) {
        for (AccountType type : values()) {
            if (type.code.equalsIgnoreCase(code)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Invalid account type. Use S (Savings) or C (Checking)");
    }
}
