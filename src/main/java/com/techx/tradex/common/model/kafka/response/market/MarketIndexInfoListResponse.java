package com.techx.tradex.common.model.kafka.response.market;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class MarketIndexInfoListResponse {
    private String code;
    private String time;
    private double open;
    private double high;
    private double low;
    private double last;
    private double change;
    private double rate;
    private int tradingVolume;
    private int tradingValue;
    @JsonIgnore
    private int highlightNumber;
    private String market;
    private String indexName;
    private String indexNameEn;
    public boolean isHighlight;

    @JsonProperty("isHighlight")
    public boolean isHighlight() {
        return isHighlight;
    }

}

