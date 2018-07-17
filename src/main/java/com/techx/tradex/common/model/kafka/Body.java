package com.techx.tradex.common.model.kafka;

public interface Body {
    String getPartitionKey();
    String getMessageKey();
}
