package com.techx.tradex.common.model.kafka.response.market;

import lombok.Data;

@Data
public class MarketIndexResponse {
    private String code;
    private String market;
    private String indexName;
    private String indexNameEn;
    private boolean isHighLight;

}

