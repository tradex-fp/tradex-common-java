package com.techx.tradex.common.model.kafka.response.market;

import lombok.Data;

@Data
public class MarketStockForeignerResponse {

    private int last;
    private int open;
    private int high;
    private int low;
    private int change;
    private double rate;
    private int tradingVolume;
    private int tradingValue;
    private String date;
    private int foreignerBidVolume;
    private int foreignerOfferVolume;
    private int foreignerTotalRoom;
    private int foreignerCurrentRoom;
    private double foreignerBuyAbleRatio;
    private double foreignerHoldRatio;
    private int foreignerChangeVolume;
    private int foreignerHoldVolume;

}
