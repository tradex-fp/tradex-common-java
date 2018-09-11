package com.techx.tradex.common.model.kafka.response.market;

import lombok.Data;

@Data
public class MarketEtfIndexDailyResponse {

    private String etfCode;
    private String date;
    private double last;
    private double open;
    private double high;
    private double low;
    private double change;
    private double rate;
}
