package org.example;

import java.math.BigDecimal;

public enum ToppingOptions {
    MIX_INS(true, "0.75", "1.00", "1.25", "0.35", "0.50", "0.65"),
    BAKERY(true, "1.00", "1.25", "1.50", "0.50", "0.65", "0.75"),
    REGULAR(false, "0.00", "0.00", "0.00", "0.00", "0.00", "0.00"),
    SAUCE(false, "0.00", "0.00", "0.00", "0.00", "0.00", "0.00");


    private final boolean premium;
    private final BigDecimal smallPrice;
    private final BigDecimal mediumPrice;
    private final BigDecimal largePrice;
    private final BigDecimal smallExtra ;
    private final BigDecimal mediumExtra;
    private final BigDecimal largeExtra;


    ToppingOptions(boolean premium, String small, String medium, String large, String smallExtra, String mediumExtra, String largeExtra) {
        this.premium = premium;
        this.smallPrice = new BigDecimal(small);
        this.mediumPrice = new BigDecimal(medium);
        this.largePrice = new BigDecimal(large);
        this.smallExtra = new BigDecimal(smallExtra);
        this.mediumExtra = new BigDecimal(mediumExtra);
        this.largeExtra = new BigDecimal(largeExtra);


    }

    public boolean isPremium() {
        return premium;
    }

    public BigDecimal getPrice(Size size, boolean extra) {
        switch (size) {
            case SMALL:
                if (extra) {
                    return smallExtra;
                }
                return smallPrice;
            case MEDIUM:
                if (extra) {
                    return mediumExtra;
                }
                return mediumPrice;
            case LARGE:
                if(extra) {
                    return largeExtra;
                }
                return largePrice;
        }
        return BigDecimal.ZERO;
    }








}
