package org.example;

import java.math.BigDecimal;
import java.util.List;

public class IceCream implements OrderItem {

    private static final BigDecimal SMALL_PRICE = new BigDecimal("3.50");
    private static final BigDecimal MEDIUM_PRICE = new BigDecimal("5.50");
    private static final BigDecimal LARGE_PRICE = new BigDecimal("7.50");
    private static final BigDecimal DIPPED_WAFFLE = new BigDecimal("1.00");

    private String flavor;
    private Size size;
    private List<Topping> toppings;
    private boolean waffleBowl;

    public IceCream(String flavor, Size size, List<Topping> toppings, boolean waffleBowl) {
        this.flavor = flavor;
        this.size = size;
        this.toppings = toppings;
        this.waffleBowl = waffleBowl;
    }

    public String getFlavor() {
        return flavor;
    }

    public Size getSize() {
        return size;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public boolean isWaffleBowl() {
        return waffleBowl;
    }

    //HELPER OZ TEXT
    private String getOzPerSize() {
        switch (size) {
            case SMALL:
                return "4 oz";
            case MEDIUM:
                return "8 oz";
            case LARGE:
                return "12 oz";
        }
        return "";
    }

    //HELPER BASE PRICE ONLY
    private BigDecimal getBasePrice() {
        switch (size) {
            case SMALL:
                return SMALL_PRICE;
            case MEDIUM:
                return MEDIUM_PRICE;
            case LARGE:
                return LARGE_PRICE;
        }
        return BigDecimal.ZERO;
    }

    //BASE + TOPPING &/OR UPGRADE
    @Override
    public BigDecimal getPrice() {

        BigDecimal price = getBasePrice();

        for (Topping topping : toppings) {
            price = price.add(topping.getPrice(size));
        }
        if (waffleBowl) {
            price = price.add(DIPPED_WAFFLE);
        }
        return price;
    }

    @Override
    public String getDescription() {
        StringBuilder description = new StringBuilder();

        // BASE/FLAVOR
        String name = size.getDisplayName() + " " + flavor + " Ice Cream " + "(" + getOzPerSize() + ")";
        description.append(String.format("%-40s$%.2f%n", name, getBasePrice()));
        // UPGRADE
        if (waffleBowl) {
            String upgradeName = "   Chocolate-dipped waffle bowl";
            description.append(String.format("%-40s$%.2f%n", upgradeName, DIPPED_WAFFLE));
        }
        //TOPPING
        for (Topping topping : toppings) {
            String toppingName = "   + " + topping.getName();

            if (topping.isExtra()) {
                toppingName += " (additional)";
            }

            // 2. if premium, append with price
            if (topping.isPremium()) {
                description.append(String.format("%-40s$%.2f%n", toppingName, topping.getPrice(size)));
            } else {
                description.append(String.format("%s%n", toppingName));
            }
        }
        String total = "   Item Total";
        description.append(String.format("%-40s$%.2f%n", total, getPrice()));
        return description.toString();
    }
}
