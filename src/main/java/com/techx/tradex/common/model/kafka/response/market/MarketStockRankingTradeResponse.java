package com.techx.tradex.common.model.kafka.response.market;

import lombok.Data;

@Data
public class MarketStockRankingTradeResponse {
    private String code;
    private int last;
    private int change;
    private double rate;
    private int tradingVolume;
    private int tradingValue;
    private double turnoverRate;

}
