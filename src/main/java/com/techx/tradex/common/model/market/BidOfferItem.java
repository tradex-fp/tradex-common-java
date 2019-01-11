package com.techx.tradex.common.model.market;

import lombok.Data;

@Data
public class BidOfferItem {
    private double bidPrice;
    private int bidVolume;
    private int bidVolumeChange;
    private double offerPrice;
    private int offerVolume;
    private int offerVolumeChange;
}
