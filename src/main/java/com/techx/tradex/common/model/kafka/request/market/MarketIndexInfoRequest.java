package com.techx.tradex.common.model.kafka.request.market;

import com.techx.tradex.common.model.kafka.BaseAfterLoginRequest;
import com.techx.tradex.common.utils.validator.StringValidator;
import lombok.Data;

@Data
public class MarketIndexInfoRequest extends BaseAfterLoginRequest {

    private String indexCode;

    public void validate() {
        new StringValidator("indexCode", this.getIndexCode()).empty().check();
    }
}
