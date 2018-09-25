package com.techx.tradex.common.constants;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class Common {
    public static final String SUB_NUMBER_DEFAULT = "00";
    public static final String BANK_CODE_DEFAULT = "9999";
    public static final String BANK_ACCOUNT_DEFAULT = "99999999";
    public static final int DEFAULT_MTS_PAGE_SIZE = 20;
    public static final String DEFAULT_MTS_BASE_STOCK_CODE = "000";
    public static final int DEFAULT_MTS_BASE_SEQUENCE = 0;
    public static final int DEFAULT_MTS_BASE_SEQUENCE_DESC = Integer.MAX_VALUE;
    public static final int DEFAULT_MTS_OFFSET = 0;
    public static final String DEFAULT_MTS_BASE_TIME = "080000";
    public static final String DEFAULT_MTS_BASE_TIME_DESC = "200000";

    public static final String DEFAULT_MTS_BASE_DATE() {
        return new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime());
    }

}
