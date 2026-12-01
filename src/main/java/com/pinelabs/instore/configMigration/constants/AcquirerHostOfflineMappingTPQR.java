package com.pinelabs.instore.configMigration.constants;

public enum AcquirerHostOfflineMappingTPQR {

    ZOMATO((short) 31),
    SWIGGY_DINEOUT((short) 33),
    EAZYDINER((short) 35);

    public final Short value;

    AcquirerHostOfflineMappingTPQR(Short value) {
        this.value = value;
    }
    public static Short getAcquirerHostIdFromName(String acquirerHostName)
    {
        for (AcquirerHostOfflineMappingTPQR e : AcquirerHostOfflineMappingTPQR.values()) {
            if (e.name().equals(acquirerHostName)) return e.value;
        }
        return null;
    }
    public static String getAcquirerHostNameByValue(int acquirerVal) {
        for (AcquirerHostOfflineMappingTPQR e : AcquirerHostOfflineMappingTPQR.values()) {
            if (e.value == acquirerVal) return e.name();
        }
        return null;
    }
}
