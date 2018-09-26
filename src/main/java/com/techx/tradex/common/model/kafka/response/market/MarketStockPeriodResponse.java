package com.techx.tradex.common.model.kafka.response.market;

import lombok.Data;
import org.apache.commons.math3.util.Precision;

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

    public void setRate(double rate) {
        this.rate = Precision.round(rate, 2);
    }

    public void setHoldRatio(double holdRatio) {
        this.holdRatio = Precision.round(holdRatio, 2);
    }

    public void setBuyAbleRatio(double buyAbleRatio) {
        this.buyAbleRatio = Precision.round(buyAbleRatio, 2);
    }

}

