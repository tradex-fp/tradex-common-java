package com.techx.tradex.common.model.kafka.response.market;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class MarketIndexResponse {
    private String code;
    private String market;
    private String indexName;
    private String indexNameEn;
    @JsonProperty("isHighlight")
    private boolean isHighlight;

}

