package com.techx.tradex.common.model.kafka.request.market;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.techx.tradex.common.constants.Common;
import com.techx.tradex.common.constants.MarketTypeEnum;
import com.techx.tradex.common.constants.StockRankingUpDownEnum;
import com.techx.tradex.common.model.kafka.BaseAfterLoginRequest;
import com.techx.tradex.common.utils.DefaultUtils;
import com.techx.tradex.common.utils.validator.CombineValidator;
import com.techx.tradex.common.utils.validator.NumberValidator;
import com.techx.tradex.common.utils.validator.StringValidator;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.util.Date;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MarketStockRankingUpDownRequest extends BaseAfterLoginRequest {

    private String marketType;
    private String upDownType;
    private String fromDate = Common.DEFAULT_MTS_BASE_DATE();
    private String toDate = Common.DEFAULT_MTS_BASE_DATE();
    private Integer offSet = Common.DEFAULT_MTS_OFFSET;
    private Integer fetchCount = Common.DEFAULT_MTS_PAGE_SIZE;

    public void validate() {
        new CombineValidator()
                .add(new StringValidator("upDownType", this.getUpDownType()).empty())
                .add(new StringValidator("fromDate", this.getFromDate())
                        .empty(new Date()).format(DefaultUtils.DATE_FORMAT_VALIDATOR)).
                add(new StringValidator("toDate", this.getToDate())
                        .empty(new Date()).format(DefaultUtils.DATE_FORMAT_VALIDATOR))
                .add(new NumberValidator("fetchCount", this.getFetchCount()).min(0).eq())
                .add(new NumberValidator("offSet", this.getOffSet()).min(0).eq())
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

    public String getUpDownType() {
        if (upDownType.equalsIgnoreCase(StockRankingUpDownEnum.UP.name())) {
            upDownType = StockRankingUpDownEnum.UP.name();
        } else {
            upDownType = StockRankingUpDownEnum.DOWN.name();
        }
        return upDownType;
    }
}
