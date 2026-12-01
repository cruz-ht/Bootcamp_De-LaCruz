package org.example;

import javax.print.DocFlavor;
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


    @Override
    public BigDecimal getPrice() {
        BigDecimal price;

        switch (size) {
            case SMALL:
                price = SMALL_PRICE;
                break;
            case MEDIUM:
                price = MEDIUM_PRICE;
                break;
            case LARGE:
                price = LARGE_PRICE;
                break;
            default:
                price = BigDecimal.ZERO;
        }
        //TOPPING
        for (Topping topping: toppings) {
           price = price.add(topping.getPrice(size));
        }
        //UPGRADE ADD
        if(isWaffleBowl()){
            price = price.add(DIPPED_WAFFLE);
        }
        return price;
    }

    @Override
    public String getDescription() {
        return "";
    }
}
