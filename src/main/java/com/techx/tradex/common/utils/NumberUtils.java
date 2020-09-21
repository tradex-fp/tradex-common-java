package com.techx.tradex.common.utils;

import lombok.experimental.UtilityClass;

@UtilityClass
public class NumberUtils {
    public static Double round2Decimal(Double number) {
        if (number == null) {
            return null;
        }
        return ((double) Math.round(number * 100)) / 100;
    }

    public static Double round1Decimal(Double number) {
        if (number == null) {
            return null;
        }
        return ((double) Math.round(number * 10)) / 10;
    }

}

