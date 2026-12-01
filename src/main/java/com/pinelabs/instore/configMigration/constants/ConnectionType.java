package com.pinelabs.instore.configMigration.constants;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ConnectionType {

    DIALUP_SERIAL(1,"DIALUP_SERIAL"),
    DIALUP_WIFI_GPRS_ETHERNET(2,"DIALUP_WIFI_GPRS_ETHERNET");

    private final Integer ConnectionTypeId;
    private final String connectionName;
}
