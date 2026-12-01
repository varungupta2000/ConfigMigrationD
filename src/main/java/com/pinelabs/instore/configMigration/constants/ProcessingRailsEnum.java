package com.pinelabs.instore.configMigration.constants;

public enum ProcessingRailsEnum {
    UPI("UPI"),

    BHARAT_QR("BHARAT_QR"),

    CBDC("CBDC");

    private String value;

    ProcessingRailsEnum(String value) {
        this.value = value;
    }
}