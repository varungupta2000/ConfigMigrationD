package com.pinelabs.instore.configMigration.constants;

public enum AcquirerHostOfflineMappingBQR {
    HDFC(1),
    AXIS(5),
    AMEX(7),
    ICICI(8),
    SBI(13),
    INDUSIND(14),
    FEDERAL(15),
    YESBANK(20),
    KOTAK(24),
    SIBUPI(25),
    INDIANBANKUPI(26),
    BOB(30),
    HDFC_VYAPAR(32),
    PLURAL(71);

    private final int value;

    AcquirerHostOfflineMappingBQR(Integer value) {
        this.value = value;
    }

    public static String getAcquirerHostNameByValue(int acquirerVal) {
        for (AcquirerHostOfflineMappingBQR e : AcquirerHostOfflineMappingBQR.values()) {
            if (e.value == acquirerVal) return e.name();
        }
        return null;
    }
}
