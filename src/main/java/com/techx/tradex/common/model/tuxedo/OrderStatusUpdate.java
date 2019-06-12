package com.techx.tradex.common.model.tuxedo;

import lombok.Data;

@Data
public class OrderStatusUpdate {
    private String orderNo;
    private String originalOrderNo;
    private String price;
    private String qty;
    private String accountNo;
    private String tradingType;
    private String marketType;
    private String time;
    private String crrtCnclQty;
    private String exeNo;
    private String exePrice;
    private String exeQty;
    private String totalQty;
    private String username;
    private String stockCode;
    private String subNo;
    private String status;
}
