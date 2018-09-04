package com.techx.tradex.common.constants;

public enum MarketTypeEnum {

    HOSE("01", "HOSE"), UPCOM("31", "UPCOM"), HNX("11", "HNX"), ETF("04", "ETF"), FUND("03", "FUND");

    private String exchange;
    private String description;

    MarketTypeEnum(String exchange, String description) {
        this.exchange = exchange;
        this.description = description;
    }

    public static MarketTypeEnum from(String exchange) {
        if (exchange.equalsIgnoreCase(HOSE.exchange)) {
            return HOSE;
        }
        if (exchange.equalsIgnoreCase(UPCOM.exchange)) {
            return UPCOM;
        }
        if (exchange.equalsIgnoreCase(HNX.exchange)) {
            return HNX;
        }
        if (exchange.equalsIgnoreCase(ETF.exchange)) {
            return ETF;
        }
        if (exchange.equalsIgnoreCase(FUND.exchange)) {
            return FUND;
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
