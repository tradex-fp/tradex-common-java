package com.techx.tradex.common.model.kafka.response.market;

import lombok.Data;

@Data
public class MarketPutThroughDealResponse {
    private String code;
    private String time;
    private String confirmNumber;
    private int matchPrice;
    private int matchVolume;
    private int ptVolume;
    private int ptValue;
    private boolean isCancel;

}
