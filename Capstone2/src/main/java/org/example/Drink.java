package org.example;

import java.math.BigDecimal;

public class Drink implements OrderItem {
    private static final BigDecimal SMALL_DRINK = new BigDecimal("2.00");
    private static final BigDecimal MEDIUM_DRINK = new BigDecimal("2.50");
    private static final BigDecimal LARGE_DRINK = new BigDecimal("3.00");

    private Size size;
    private String flavor;

    public Drink(Size size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public Size getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    //BASE HELPER
    private BigDecimal getBasePrice() {
        switch (size) {
            case SMALL:
                return SMALL_DRINK;
            case MEDIUM:
                return MEDIUM_DRINK;
            case LARGE:
                return LARGE_DRINK;
        }
        return BigDecimal.ZERO;
    }

    @Override
    public BigDecimal getPrice() {
        return getBasePrice();
    }

    @Override
    public String getDescription() {
        String name = size.getDisplayName() + " " + flavor;
        return String.format("%-40s$%.2f%n", name, getPrice());
    }
}
