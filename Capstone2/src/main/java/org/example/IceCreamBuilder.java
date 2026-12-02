package org.example;

import java.util.ArrayList;
import java.util.List;

public class IceCreamBuilder {
    private String flavor;
    private Size size;
    private List<Topping> toppings;
    private boolean waffleBowl;


    public IceCreamBuilder() {
        this.toppings = new ArrayList<>();
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public void setWaffleBowl(boolean waffleBowl) {
        this.waffleBowl = waffleBowl;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public IceCream build() {
        return new IceCream(flavor, size, toppings, waffleBowl);
    }
}
