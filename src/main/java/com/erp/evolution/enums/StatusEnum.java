package com.erp.evolution.enums;

public enum StatusEnum {

    PENDING("Pending"),
    APPROVED("Approved"),
    IN_PROGRESS("In Progress"),
    CONCLUDED("Concluded"),
    FAILED("Failed"),
    QUOTE("Quote"),
    CANCELED("Canceled");

    private String statusName;

    StatusEnum(String statusName) {
        this.statusName = statusName;
    }

    public String getStatusName() {
        return statusName;
    }

}
