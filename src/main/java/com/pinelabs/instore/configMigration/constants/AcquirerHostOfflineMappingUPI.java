package com.pinelabs.instore.configMigration.constants;

import lombok.Getter;

@Getter
public enum AcquirerHostOfflineMappingUPI {
    HDFC(2),
    AXIS(3),
    ICICI(4),
    HSBC(6),
    IDFC(29),
    AIRTEL(12),
    RBL(23),
    AMAZON(17),
    KOTAK(34),
    PHONEPE(52),
    TABBY(58),
    TAMARA(60),
    PINE_AXIS(62),
    KOTAK_JUSPAY(65),
    BARCLAYS(66);

    private final int value;

    AcquirerHostOfflineMappingUPI(Integer value) {
        this.value = value;
    }

    public static String getAcquirerHostNameByValue(int acquirerVal) {
        for (AcquirerHostOfflineMappingUPI e : AcquirerHostOfflineMappingUPI.values()) {
            if (e.value == acquirerVal) return e.name();
        }
        return null;
    }

    public static Short getAcquirerHostIdFromName(String acquirerHostName)
    {
        for (AcquirerHostOfflineMappingUPI e : AcquirerHostOfflineMappingUPI.values()) {
            if (e.name().equals(acquirerHostName)) return (short) e.value;
        }
        return null;
    }
}
