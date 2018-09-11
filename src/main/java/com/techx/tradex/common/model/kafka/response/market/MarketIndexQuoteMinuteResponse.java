package com.techx.tradex.common.model.kafka.response.market;

import lombok.Data;

@Data
public class MarketIndexQuoteMinuteResponse {

    private String code;
    private String time;
    private int last;
    private int open;
    private int high;
    private int low;
    private int tradingVolume;
    private int tradingValue;
    private int lastValue;

    private int mod;
}
