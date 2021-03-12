package com.techx.tradex.common.constants;

public enum BullBearOrderStatusEnum {
    QUEUE, //open-position order (LO) has been sent and is waiting to be matched
    FULLY_FILLED,
    PARTIALLY_MATCHED, //status of LO
    CANCELLED,
    FAILED,
    EXPIRED
}
