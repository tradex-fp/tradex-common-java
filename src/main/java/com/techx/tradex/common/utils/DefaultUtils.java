package com.techx.tradex.common.utils;

import com.techx.tradex.common.utils.validator.IValidator;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class DefaultUtils {
    public static final SimpleDateFormat DATE_FORMAT() {
        return new SimpleDateFormat("yyyyMMdd");
    }

    public static final SimpleDateFormat ES_DATE_FORMAT() {
        return new SimpleDateFormat("yyyy-MM-dd'T'hh:mm:ssZ");
    }

    public static final SimpleDateFormat FB_DATE_FORMAT() {
        return new SimpleDateFormat("MM/dd/yyyy");
    }

    public static final IValidator<String> DATE_FORMAT_VALIDATOR = i -> {
        try {
            return DATE_FORMAT().parse(i);
        } catch (ParseException e) {
            return null;
        }
    };
}
