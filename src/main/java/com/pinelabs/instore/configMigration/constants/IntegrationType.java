package com.pinelabs.instore.configMigration.constants;


import lombok.Getter;

@Getter
public enum IntegrationType {
    INTEGRATED("Integrated"),
    STANDALONE("Standalone"),
    HYBRID("Hybrid");

    private final String value;

    IntegrationType(String value) {
        this.value = value;
    }

}

