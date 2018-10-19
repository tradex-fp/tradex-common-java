package com.techx.tradex.common.utils;

import com.techx.tradex.common.utils.validator.IValidator;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class DefaultUtils {
    private DefaultUtils() {
    }

    public static final SimpleDateFormat DATE_FORMAT() {
        return new SimpleDateFormat("yyyyMMdd");
    }

    public static final SimpleDateFormat DATETIME_FORMAT() {
        return new SimpleDateFormat("yyyyMMddHHmmss");
    }

    public static final SimpleDateFormat TIME_DATE_FORMAT() {
        return new SimpleDateFormat("yyyyMMddkkmmss");
    }

    public static final SimpleDateFormat ES_DATE_FORMAT() {
        return new SimpleDateFormat("yyyy-MM-dd'T'hh:mm:ssZ");
    }

    public static final SimpleDateFormat FB_DATE_FORMAT() {
        return new SimpleDateFormat("MM/dd/yyyy");
    }

    public static final DateTimeFormatter FRIEDNLY_DATE_FORMAT() {
        return DateTimeFormatter.ISO_DATE_TIME;
    }

    public static final String friendlyFormat(Date date) {
        return FRIEDNLY_DATE_FORMAT().toFormat().format(date);
    }

    public static final IValidator<String> DATE_FORMAT_VALIDATOR = i -> {
        try {
            return DATE_FORMAT().parse(i);
        } catch (ParseException e) {
            return null;
        }
    };
    public static final IValidator<String> DATETIME_FORMAT_VALIDATOR = i -> {
        try {
            return DATETIME_FORMAT().parse(i);
        } catch (ParseException e) {
            return null;
        }
    };
}
