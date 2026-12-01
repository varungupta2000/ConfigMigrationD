package com.pinelabs.instore.configMigration.constants;

import lombok.Getter;

@Getter
public enum GenericBulkConstants {

    ACQUIRER_CHARGE_SLIP_PAYMENT_TYPE(171),
    HOMESCREEN_POS_REQUEST_TYPE(170),
    PAYMENT_MODE_MERCHANT_REQUEST_TYPE(172),
    OFFER_ENGINE_ONBOARDING_REQUEST_TYPE(173),
    CONFIG_POS_LEVEL_ASSOCIATION_FLAG(174),
    TXN_TYPE_UPLOADER(176);
    private final Integer value;

    GenericBulkConstants(Integer value) {
        this.value = value;
    }
}
