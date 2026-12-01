package com.pinelabs.instore.configMigration.constants;

public enum IntegrationMode {
    S2S("S2S"),
    LIST_OF_CLOUD("List of cloud");

    private final String value;

    IntegrationMode(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
