package com.techx.tradex.common.model.kafka.request.market;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.techx.tradex.common.constants.Common;
import com.techx.tradex.common.constants.MarketTypeEnum;
import com.techx.tradex.common.constants.StockRankingSortTypeEnum;
import com.techx.tradex.common.model.kafka.BaseAfterLoginRequest;
import com.techx.tradex.common.utils.ConvertUtils;
import com.techx.tradex.common.utils.validator.CombineValidator;
import com.techx.tradex.common.utils.validator.NumberValidator;
import com.techx.tradex.common.utils.validator.StringValidator;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MarketStockRankingTradeRequest extends BaseAfterLoginRequest {

    private String marketType;
    private String sortType;
    private Integer offSet = Common.DEFAULT_MTS_OFFSET;
    private Integer fetchCount = Common.DEFAULT_MTS_PAGE_SIZE;

    public void validate() {
        new CombineValidator()
                .add(new StringValidator("sortType", this.getSortType()).empty())
                .add(new NumberValidator("fetchCount", this.getFetchCount()).min(0).eq())
                .check();
    }

    public String getMarketType() {
        if (marketType == null) {
            return "";
        }
        if (StringUtils.equalsIgnoreCase(marketType, MarketTypeEnum.HNX.getDescription())) {
            marketType = MarketTypeEnum.HNX.getDescription();
        } else if (StringUtils.equalsIgnoreCase(marketType, MarketTypeEnum.HOSE.getDescription())) {
            marketType = MarketTypeEnum.HOSE.getDescription();
        } else if (StringUtils.equalsIgnoreCase(marketType, MarketTypeEnum.UPCOM.getDescription())) {
            marketType = MarketTypeEnum.UPCOM.getDescription();
        } else {
            marketType = "";
        }
        return marketType;
    }

    public String getSortType() {
        sortType = ConvertUtils.removeAllSpaceAndTab(sortType);
        if (sortType.equalsIgnoreCase(StockRankingSortTypeEnum.TRADING_VOLUME.getField())) {
            sortType = StockRankingSortTypeEnum.TRADING_VOLUME.getField();
        } else if (sortType.equalsIgnoreCase(StockRankingSortTypeEnum.TURNOVER_RATE.getField())) {
            sortType = StockRankingSortTypeEnum.TURNOVER_RATE.getField();
        } else {
            sortType = StockRankingSortTypeEnum.TRADING_VALUE.getField();
        }
        return sortType;
    }
}
