package com.techx.tradex.common.model.kafka.response.market;

import lombok.Data;

@Data
public class MarketStockQuoteMinuteResponse {

    private String code;
    private String time;
    private String actualTime;
    private int last;
    private int open;
    private int high;
    private int low;
    private int tradingVolume;
    private int tradingValue;
    private long lastValue;
}
