package com.techx.tradex.common.model.kafka;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BodyWrapper implements Body {
    private Object realBody;

    @Override
    public String getPartitionKey() {
        return null;
    }

    @Override
    public String getMessageKey() {
        return null;
    }
}
