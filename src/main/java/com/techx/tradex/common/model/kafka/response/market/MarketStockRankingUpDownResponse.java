package com.techx.tradex.common.model.kafka.response.market;

import lombok.Data;

@Data
public class MarketStockRankingUpDownResponse {
    private String code;
    private int last;
    private int change;
    private double rate;
    private int tradingVolume;
    private int upDownChange;
    private double upDownRate;
    private int startPrice;
    private int endPrice;

}
