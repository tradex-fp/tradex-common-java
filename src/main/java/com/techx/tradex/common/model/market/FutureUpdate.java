package com.techx.tradex.common.model.market;


import lombok.Data;

@Data
public class FutureUpdate {
    private String code;
    private String time;
    private Double open;
    private Double high;
    private Double low;
    private Double close;
    private Double change;
    private Double rate;
    private String highTime;
    private String lowTime;
    private Double bidPrice;
    private Double offerPrice;
    private Double ceilingPrice;
    private Double floorPrice;
    private Double averagePrice;
    private Double referencePrice;
    private Double basis;
    private Double mBasis;
    private Double tBasis;
    private Double tPrice;
    private Double disparity;
    private Double disparityRate;
    private Long tradingVolume;
    private Double tradingValue;
    private Long bidVolume;
    private Long offerVolume;
    private Long totalBidVolume;
    private Long totalBidCount;
    private Long totalOfferVolume;
    private Long totalOfferCount;
    private Long foreignerBuyVolume;
    private Long foreignerSellVolume;
    private Long foreignerTotalRoom;
    private Long foreignerCurrentRoom;
    private Double holdRatio;
    private Long holdVolume;
    private Double buyAbleRatio;
    private String matchedBy;
    private Integer sequence;
}
