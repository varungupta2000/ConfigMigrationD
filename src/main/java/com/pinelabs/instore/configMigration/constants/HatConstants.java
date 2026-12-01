package com.pinelabs.instore.configMigration.constants;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class HatConstants {
    @Getter
    public enum BQRHats {
        BQR_STANDALONE_HAT(25344),
        BQR_INTEGRATION_HAT(5123);

        private final int value;
        BQRHats(Integer value) {
            this.value = value;
        }
    }

    @Getter
    public enum CBDCHats {
        CBDC_STANDALONE_HAT(25474),
        CBDC_INTEGRATION_HAT(5570);

        private final int value;
        CBDCHats(Integer value) {
            this.value = value;
        }
    }

    @Getter
    public enum TPWHats {
        TPW_STANDALONE_SALE(25393),
        TPW_STANDALONE_GET_STATUS_ANY(25395),
        TPW_STANDALONE_GET_STATUS_LAST(25394),
        TPW_STANDALONE_VOID(25396),
        TPW_STANDALONE_REPRINT_LAST(25108),
        TPW_STANDALONE_REPRINT_ANY(25109),
        TPW_SERIAL_SALE(5102),
        TPW_SERIAL_GET_STATUS_ANY(5113),
        TPW_SERIAL_GET_STATUS_LAST(5112),
        TPW_SERIAL_VOID(5104);

        private final int value;
        TPWHats(Integer value) {
            this.value = value;
        }
        public static List<Integer> getTPWHatList()
        {
            List<Integer> tpwHatList = new ArrayList<>();
            for(TPWHats e : TPWHats.values())
                tpwHatList.add(e.getValue());

            return tpwHatList;
        }
    }

}
