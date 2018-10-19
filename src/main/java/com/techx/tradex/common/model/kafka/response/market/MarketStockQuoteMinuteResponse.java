package com.techx.tradex.common.model.kafka.response.market;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

@Data
public class MarketStockQuoteMinuteResponse {

    private String code;
    private String time;
    @JsonIgnore
    private String actualTime;
    private int last;
    private int open;
    private int high;
    private int low;
    private long tradingVolume;
    private long tradingValue;
    private long lastValue;
}
