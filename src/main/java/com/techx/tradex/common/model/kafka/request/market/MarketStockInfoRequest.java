package com.techx.tradex.common.model.kafka.request.market;

import com.techx.tradex.common.utils.validator.StringValidator;
import lombok.Data;

@Data
public class MarketStockInfoRequest {
    private String stockCode;

    public void validate() {
        new StringValidator("stockCode", this.getStockCode()).empty();
    }
}
