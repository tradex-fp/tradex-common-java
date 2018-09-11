package com.techx.tradex.common.model.kafka.request.market;

import com.techx.tradex.common.constants.Common;
import lombok.Data;

@Data
public class MarketListedStockRequest {

    private String marketType;
    private String securitiesType;
    private String stockCode = Common.DEFAULT_MTS_BASE_STOCK_CODE;
    private Integer fetchCount = Common.DEFAULT_MTS_PAGE_SIZE;

    public String getStockCode() {
        if (stockCode == null) {
            stockCode = "";
        }
        return stockCode;
    }
}
