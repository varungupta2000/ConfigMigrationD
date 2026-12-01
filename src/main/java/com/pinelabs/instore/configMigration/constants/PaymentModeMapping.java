package com.pinelabs.instore.configMigration.constants;


import lombok.Getter;

import java.util.Arrays;
import java.util.Map;   
import java.util.Optional;
import java.util.stream.Collectors;

public enum PaymentModeMapping {

    CARD                    ("CARD",                    "Card",                    "Sale"),
    LOUNGE                  ("Lounge",                  "Lounge",                  null),
    PGATPOS                 ("PG@POS",                  "PG@POS",                  "PG Card Payment"),
    BHARAT_QR               ("Bharat QR",               "Bharat QR",               "Bharat QR Sale"),
    DYNAMIC_QR_UPI          ("Dynamic QR (UPI)",        "Dynamic QR (UPI)",        "UPI Payment"),
    BANK_EMI                ("Bank EMI",                "Bank EMI",                null),
    BRAND_EMI               ("Brand EMI",               "Brand EMI",               "Instant Cashback"),
    CARDLESS_BANK_EMI       ("Cardless Bank Emi",       "Cardless Emi",            "Brand EMI"),
    PAY_BY_POINTS           ("Pay By Points (Rewards)", "Pay By Points (Rewards)", "Redeem Points"),
    PLUXEE                  ("Pluxee",                  "Third Party Wallet",      "Sale"),
    CASH_ON_DELIVERY        ("Cash On Delivery",        "Cash On Delivery",        null),
    CLOUD_BASED_TRANSACTION ("Cloud Based Transaction", "Cloud Based Transaction", "Sale"),
    PAY_LATER_FLEXIPAY      ("Pay Later (Flexipay)",    "Pay Later (Flexipay)",    "Bank EMI"),
    MY_EMI                  ("My EMI",                  "My EMI",                  null),
    PINE_PERKS              ("Pine Perks",              "Pine Perks",              "Redeem"),
    GIFT_CARD_QC            ("Gift Card (QC)",          "Gift Card (QC)",          "Card Activation"),
    DEBIT_CARD_ELIGIBILITY  ("Debit Card Eligibility",  "Debit Card Eligibility",  null),
    CARDLESS_BNPL           ("Cardless BNPL",           "Cardless BNPL",           "Bank"),
    PHONEPE_WALLET          ("PhonePe Wallet",          "PhonePe Wallet",          "Sale Request"),
    DISTRICT_PAY            ("District Pay",            "District Pay",            null),
    TATA_NEU_GIFT_CARD      ("Tata Neu Gift Card",      "Tata Neu Gift Card",      "Redeem"),
    SCAN_AND_GO             ("Scan & Go",               "Scan & Go",               null),
    PAY_BY_LINK             ("Pay by Link",             "Pay by Link",             "PG Card Payment sale"),
    PAY4                    ("Pay4",                    "Pay4",                    "Sale");

    private final String paymentModeName;
    @Getter
    private final String displayName;
    @Getter
    private final String featureCode;

    private static final Map<String, PaymentModeMapping> BY_PAYMENT_MODE_NAME =
            Arrays.stream(values())
                    .collect(Collectors.toMap(m -> m.paymentModeName, m -> m));

    PaymentModeMapping(String paymentModeName, String displayName, String featureCode) {
        this.paymentModeName = paymentModeName;
        this.displayName     = displayName;
        this.featureCode     = featureCode;
    }

    public boolean isDirect()       { return featureCode == null; }

    public static Optional<PaymentModeMapping> findByPaymentModeName(String name) {
        return Optional.ofNullable(BY_PAYMENT_MODE_NAME.get(name));
    }
}
