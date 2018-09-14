package com.techx.tradex.common.model.kafka.response.market;

import lombok.Data;

@Data
public class MarketPutThroughAdvertiseResponse {
    private String code;
    private String time;
    private String secId;
    private String traderId;
    private String sellBuyType;
    private double price;
    private int quantity;
    private int ptVolume;
    private int ptValue;
    private String contact;
    private boolean isCancel;
}
