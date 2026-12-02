package org.example;

import java.math.BigDecimal;

public class Topping {
    private String name;
    private ToppingOptions category;
    private boolean extra;

    public Topping(String name, ToppingOptions category, boolean extra) {
        this.name = name;
        this.category = category;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public ToppingOptions getCategory() {
        return category;
    }

    public boolean isExtra() {
        return extra;
    }

    public BigDecimal getPrice(Size size) {
        return category.getPrice(size, extra);
    }

    public boolean isPremium() {
        return category.isPremium();
    }

}
