package com.techx.tradex.common.model.kafka;

public interface DefaultParitionBody extends Body {
    default String getPartitionKey() {
        return this.getClass().getSimpleName();
    }

    default String getMessageKey() {
        return null;
    }
}
