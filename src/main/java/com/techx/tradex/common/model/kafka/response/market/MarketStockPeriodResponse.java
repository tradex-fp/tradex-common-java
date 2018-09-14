package com.techx.tradex.common.model.kafka.response.market;

import lombok.Data;

@Data
public class MarketStockPeriodResponse {
    private double last;
    private double open;
    private double high;
    private double low;
    private double change;
    private double rate;
    private Integer tradingVolume;
    private double tradingValue;
    private String date;
    private Integer dayCount;
    private int holdVolume;
    private double holdRatio;
    private double buyAbleRatio;
}

