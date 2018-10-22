package com.techx.tradex.common.model.kafka.response.market;

import lombok.Data;
import org.apache.commons.math3.util.Precision;

@Data
public class MarketStockFeedResponse {
    private String code;
    private double last;
    private double open;
    private double high;
    private double low;
    private long tradingVolume;
    private String date;
    private long seconds;

    public void setLast(double last) {
        this.last = Precision.round(last, 2);
    }

    public void setOpen(double open) {
        this.open = Precision.round(open, 2);
    }

    public void setHigh(double high) {
        this.high = Precision.round(high, 2);
    }

    public void setLow(double low) {
        this.low = Precision.round(low, 2);
    }

}

