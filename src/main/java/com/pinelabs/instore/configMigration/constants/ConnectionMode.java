package com.pinelabs.instore.configMigration.constants;

import lombok.Getter;

@Getter
public enum ConnectionMode {
    WIFI("WIFI"),
    MOBILE("MOBILE"),
    ETHERNET("ETHERNET"),
    NONE("NONE");

    private final String value;

    ConnectionMode(String value) {
        this.value = value;
    }

    public static boolean isValidValue(String input) {
        if (input == null) {
            return false;
        }
        for (ConnectionMode mode : values()) {
            if (mode.value.equalsIgnoreCase(input)) {
                return true;
            }
        }
        return false;
    }
}
