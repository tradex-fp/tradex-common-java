package com.techx.tradex.common.model.kafka.response.market;

import lombok.Data;
import org.apache.commons.math3.util.Precision;

import java.util.ArrayList;
import java.util.List;

@Data
public class MarketStockInfoResponse {
    private double last;
    private double open;
    private double high;
    private double low;
    private double change;
    private double rate;
    private Integer tradingVolume;
    private double tradingValue;
    private String code;
    private String companyName;
    private String companyNameEn;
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

    private List<PriceItem> bidOfferList = new ArrayList<>();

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

    public void setRate(double rate) {
        this.rate = Precision.round(rate, 2);
    }

    public void setTurnoverRate(double turnoverRate) {
        this.turnoverRate = Precision.round(turnoverRate, 2);
    }

}
