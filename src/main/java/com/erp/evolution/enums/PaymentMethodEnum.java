package com.erp.evolution.enums;

public enum PaymentMethodEnum {

    PIX("pix"),
    CASH("cash"),
    CREDIT("credit"),
    DEBIT("debit");

    private String paymentMethod;

    PaymentMethodEnum(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

}
