package org.example;

import java.math.BigDecimal;

public class Side implements OrderItem {

    private static final BigDecimal SIDE_PRICE = new BigDecimal("2.50");

    private String name;

    public Side(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public BigDecimal getPrice() {
        return SIDE_PRICE;
    }

    @Override
    public String getDescription() {
        return String.format("%-40s$%.2f%n", name, getPrice());
    }
}
