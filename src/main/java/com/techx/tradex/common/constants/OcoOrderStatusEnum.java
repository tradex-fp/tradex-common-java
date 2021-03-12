package com.techx.tradex.common.constants;

public enum OcoOrderStatusEnum {
    QUEUE, //takeProfitOrder has been sent and is waiting to be matched
    FULLY_FILLED,
    PARTIALLY_MATCHED, //same as the latest active order
    CANCELLED,
    FAILED,
    EXPIRED
}
