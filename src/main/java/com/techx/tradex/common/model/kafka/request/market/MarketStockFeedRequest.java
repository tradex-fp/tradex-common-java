package com.techx.tradex.common.model.kafka.request.market;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.techx.tradex.common.constants.Common;
import com.techx.tradex.common.constants.PeriodType;
import com.techx.tradex.common.model.kafka.BaseAfterLoginRequest;
import com.techx.tradex.common.utils.DefaultUtils;
import com.techx.tradex.common.utils.validator.CombineValidator;
import com.techx.tradex.common.utils.validator.EnumValidator;
import com.techx.tradex.common.utils.validator.StringValidator;
import lombok.Data;

import java.util.Date;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MarketStockFeedRequest extends BaseAfterLoginRequest {
    private String stockCode;
    private String feedType = PeriodType.DAILY.name();
    private String from = Common.DEFAULT_MTS_BASE_DATE_FOR_PERIOD();
    private String to = Common.DEFAULT_MTS_BASE_DATE_FOR_PERIOD();

    public void validate() {
        new CombineValidator()
                .add(new StringValidator("stockCode", this.getStockCode()).empty())
                .add(new StringValidator("from", this.getFrom())
                        .empty(new Date()).format(DefaultUtils.DATE_FORMAT_VALIDATOR))
                .add(new StringValidator("to", this.getTo())
                        .empty(new Date()).format(DefaultUtils.DATE_FORMAT_VALIDATOR))
                .add(new EnumValidator<>("periodType", this.feedType, PeriodType.class).validate())
                .check();
    }
}
