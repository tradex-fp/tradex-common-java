package com.techx.tradex.common.model.kafka.response.market;

import lombok.Data;

@Data
public class MarketStockInfoListResponse {
    private String code;
    private double open;
    private double high;
    private double low;
    private double last;
    private double change;
    private double rate;
    private int tradingVolume;
    private int tradingValue;
    private String ceilingFloorEqual;

}

