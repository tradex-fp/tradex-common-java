package com.techx.tradex.common.constants;

public enum IndexTypeEnum {

    HOSE("09", "HOSE"), UPCOM("39", "UPCOM"), HNX("19", "HNX");

    private String exchange;
    private String description;

    IndexTypeEnum(String exchange, String description) {
        this.exchange = exchange;
        this.description = description;
    }

    public static IndexTypeEnum from(String exchange) {
        if (exchange.equalsIgnoreCase(HOSE.exchange)) {
            return HOSE;
        }
        if (exchange.equalsIgnoreCase(UPCOM.exchange)) {
            return UPCOM;
        }
        if (exchange.equalsIgnoreCase(HNX.exchange)) {
            return HNX;
        }
        return null;
    }

    public String getExchange() {
        return exchange;
    }

    public String getDescription() {
        return description;
    }
}
