package org.example;

import java.math.BigDecimal;
import java.util.List;

public class IceCream implements OrderItem{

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
        return null;
    }

    @Override
    public String getDescription() {
        return "";
    }
}
