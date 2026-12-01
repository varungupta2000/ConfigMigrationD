package com.pinelabs.instore.configMigration.constants;

import lombok.Getter;

@Getter
public enum ItpsOperationType {
    UPD("UPD"),
    ADD("ADD"),
    UPD_PARAM("UPD_PARAM");
    private final String value;

    ItpsOperationType(String value) {
        this.value = value;
    }
}
