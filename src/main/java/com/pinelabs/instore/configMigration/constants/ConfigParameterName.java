package com.pinelabs.instore.configMigration.constants;

public enum ConfigParameterName {

    IS_MQTT_ENABLED_ON_FORCE_CANCEL("IS_MQTT_ENABLED_ON_FORCE_CANCEL", "To enable MQTT on Force Cancel"),
    CONNECTION_MODE("CONNECTION_MODE", "Connection Mode"),
    IS_SCREEN_SAVER_ENABLED("IS_SCREEN_SAVER_ENABLED", "To enable screen saver on POS"),
    IS_DEFAULT_PINPAD_ENABLED("IS_DEFAULT_PINPAD_ENABLED", "To enable default pinpad on POS"),
    POS_PRODUCT_ENABLED("POS_PRODUCT_ENABLED", "To enable product on POS"),
    SOUND_NOTIFICATION("SOUND_NOTIFICATION", "To enable sound notification on POS"),
    SOUND_NOTIFICATION_TEMPLATE("SOUND_NOTIFICATION_TEMPLATE", "To enable sound notification template on POS"),
    CURRENCY_CODE("CURRENCY_CODE", "To set currency code on POS"),
    FOOTER("FOOTER", "To set footer on POS"),
    IS_DECOUPLING_ENABLED("IS_DECOUPLING_ENABLED", "To enable decoupling on POS"),
    IS_TRANSACTION_SUMMARY_ENABLED("IS_TRANSACTION_SUMMARY_ENABLED", "To enable transaction summary on POS"),
    NCMC_SERVICE_CREATION_ENABLED("NCMC_SERVICE_CREATION_ENABLED", "To enable NCMC service creation on POS"),
    NCMC_LOAD_MONEY_ENABLED("NCMC_LOAD_MONEY_ENABLED", "To enable NCMC load money on POS"),
    NCMC_BALANCE_UPDATE_ENABLED("NCMC_BALANCE_UPDATE_ENABLED", "To enable NCMC balance update on POS"),
    NCMC_BALANCE_ENQUIRY_ENABLED("NCMC_BALANCE_ENQUIRY_ENABLED", "To enable NCMC balance enquiry on POS"),
    NCMC_OFFLINE_PURCHASE_ENABLED("NCMC_OFFLINE_PURCHASE_ENABLED", "To enable NCMC offline purchase on POS"),
    IS_ISM_ENABLED("IS_ISM_ENABLED", "To enable ISM on POS"),
    IS_SMS_PAY_ENABLED("IS_SMS_PAY_ENABLED", "To enable SMS Pay on POS"),
    IS_MQTT_PVM_SWITCH_ENABLED("IS_MQTT_PVM_SWITCH_ENABLED", "To enable MQTT PVM switch on POS"),
    IS_PAD_LOG_SHIPPING_ENABLED("IS_PAD_LOG_SHIPPING_ENABLED", "To enable pad log shipping on POS");

    private final String name;
    private final String description;

    ConfigParameterName(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public static String getDescriptionByName(String paramName) {
        for (ConfigParameterName e : ConfigParameterName.values()) {
            if (e.name.equals(paramName))
                return e.description;
        }
        return null;
    }
}
