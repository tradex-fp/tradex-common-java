package com.techx.tradex.common.constants;

public enum FutureTypeEnum {

    HNX("15", "HNX");

    private String exchange;
    private String description;

    FutureTypeEnum(String exchange, String description) {
        this.exchange = exchange;
        this.description = description;
    }

    public String getExchange() {
        return exchange;
    }

    public String getDescription() {
        return description;
    }
}
