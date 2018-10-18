package com.techx.tradex.common.model.kafka.response.market;

import lombok.Data;
import org.apache.commons.math3.util.Precision;

import java.util.ArrayList;
import java.util.List;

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
    private double tradingValue;
    private String ceilingFloorEqual;

    //    private String companyName;
//    private String companyNameEn;
    private String market;
    private String industry;
    private String time;
    private int ceilingPrice;
    private int floorPrice;
    private int referencePrice;
    private int averagePrice;
    private Integer normalVolume;
    private double normalValue;
    private Integer ptVolume;
    private double ptValue;
    private Integer priorVolume;
    private double turnoverRate;
    private double parValue;
    private Integer listedQuantity;
    private Integer foreignerTotalRoom;
    private Integer foreignerCurrentRoom;
    private Integer foreignerBidVolume;
    private Integer foreignerOfferVolume;

    private List<MarketStockInfoResponse.PriceItem> bidOfferList = new ArrayList<>();

    private Integer totalOfferVolume;
    private Integer totalOfferCount;
    private Integer totalBidVolume;
    private Integer totalBidCount;
    private String rights;

    private double highPrice52Weeks;
    private double lowPrice52Weeks;

    @Data
    public static class PriceItem {
        private int bidPrice;
        private int offerPrice;
        private int bidVolume;
        private int offerVolume;
        private int bidVolumeChange;
        private int offerVolumeChange;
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

    public void setLast(double last) {
        this.last = Precision.round(last, 2);
    }

    public void setChange(double change) {
        this.change = Precision.round(change, 2);
    }

    public void setRate(double rate) {
        this.rate = Precision.round(rate, 2);
    }

    public void setTradingValue(double tradingValue) {
        this.tradingValue = Precision.round(tradingValue, 2);
    }

    public void setNormalValue(double normalValue) {
        this.normalValue = Precision.round(normalValue, 2);
    }

    public void setPtValue(double ptValue) {
        this.ptValue = Precision.round(ptValue, 2);
    }

    public void setParValue(double parValue) {
        this.parValue = Precision.round(parValue, 2);
    }

    public void setHighPrice52Weeks(double highPrice52Weeks) {
        this.highPrice52Weeks = Precision.round(highPrice52Weeks, 2);
    }

    public void setLowPrice52Weeks(double lowPrice52Weeks) {
        this.lowPrice52Weeks = Precision.round(lowPrice52Weeks, 2);
    }

    public void setTurnoverRate(double turnoverRate) {
        this.turnoverRate = Precision.round(turnoverRate, 2);
    }

}

