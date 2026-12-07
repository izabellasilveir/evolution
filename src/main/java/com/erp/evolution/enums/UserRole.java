package com.erp.evolution.enums;

public enum UserRole {

    ADMIN("admin"),
    USER("user"),
    SELLER("seller"), 
    CASHIER("cashier"), 
    STOCK_KEEPER("stock keeper");

    private String role;

    UserRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }
}
