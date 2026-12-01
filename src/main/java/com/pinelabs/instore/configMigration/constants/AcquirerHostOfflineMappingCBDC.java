package com.pinelabs.instore.configMigration.constants;

public enum AcquirerHostOfflineMappingCBDC {
    HDFC(56),
    ICICI(53),
    IDFC(55),
    KOTAK(54);

    private final int value;

    AcquirerHostOfflineMappingCBDC(Integer value) {
        this.value = value;
    }

    public static String getAcquirerHostNameByValue(int acquirerVal) {
        for (AcquirerHostOfflineMappingCBDC e : AcquirerHostOfflineMappingCBDC.values()) {
            if (e.value == acquirerVal) return e.name();
        }
        return null;
    }
}
