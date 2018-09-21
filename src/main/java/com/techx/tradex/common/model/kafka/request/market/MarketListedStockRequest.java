package com.techx.tradex.common.model.kafka.request.market;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.techx.tradex.common.constants.Common;
import com.techx.tradex.common.constants.MarketTypeEnum;
import com.techx.tradex.common.constants.StockSecuritiesTypeEnum;
import com.techx.tradex.common.model.kafka.BaseAfterLoginRequest;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MarketListedStockRequest extends BaseAfterLoginRequest {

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

    public String getMarketType() {
        if (marketType.equalsIgnoreCase(MarketTypeEnum.HNX.getDescription())) {
            marketType = MarketTypeEnum.HNX.getDescription();
        } else if (marketType.equalsIgnoreCase(MarketTypeEnum.HOSE.getDescription())) {
            marketType = MarketTypeEnum.HOSE.getDescription();
        } else if (marketType.equalsIgnoreCase(MarketTypeEnum.UPCOM.getDescription())) {
            marketType = MarketTypeEnum.UPCOM.getDescription();
        } else {
            marketType = "";
        }
        return marketType;
    }

    public String getSecuritiesType() {
        if (securitiesType.equalsIgnoreCase(StockSecuritiesTypeEnum.ETF.name())) {
            securitiesType = StockSecuritiesTypeEnum.ETF.getValue();
        } else if (securitiesType.equalsIgnoreCase(StockSecuritiesTypeEnum.STOCK.name())) {
            securitiesType = StockSecuritiesTypeEnum.STOCK.getValue();
        } else if (securitiesType.equalsIgnoreCase(StockSecuritiesTypeEnum.FUNDS.name())) {
            securitiesType = StockSecuritiesTypeEnum.FUNDS.getValue();
        } else {
            securitiesType = "";
        }
        return securitiesType;
    }
}
