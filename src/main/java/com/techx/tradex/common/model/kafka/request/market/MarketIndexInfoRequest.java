package com.techx.tradex.common.model.kafka.request.market;

import com.techx.tradex.common.utils.validator.StringValidator;
import lombok.Data;

@Data
public class MarketIndexInfoRequest {

    private String indexCode;

    public void validate() {
        new StringValidator("indexCode", this.getIndexCode()).empty().check();
    }
}
