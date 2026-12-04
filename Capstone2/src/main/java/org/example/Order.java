package org.example;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private static final BigDecimal COMBO_DISCOUNT = new BigDecimal("1.50");

    private LocalDateTime orderTime;
    private List<OrderItem> items;

    public Order() {
        this.orderTime = LocalDateTime.now();
        this.items = new ArrayList<>();
    }

    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    public List<OrderItem> getItems() {
        return items;
    }


    public void addItem(OrderItem item) {
        items.add(item);
    }

    public void removeItem(OrderItem item) {
        items.remove(item);
    }

    //CHECKS IF TRAY HAS ANYTHING
    public boolean isEmpty() {
        return items.isEmpty();
    }

    public BigDecimal getSubtotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (OrderItem item : items) {
            total = total.add(item.getPrice());
        }
        return total;
    }

    //DECEMBER COMBO(new addition)
    public boolean hasDecemberCombo() {
        boolean hasIceCream = false;
        boolean hasDrink = false;
        boolean hasSide = false;

        for (OrderItem item : items) {
            if (item instanceof IceCream) {
                hasIceCream = true;
            }
            if (item instanceof Drink) {
                hasDrink = true;
            }
            if (item instanceof Side) {
                hasSide = true;
            }
        }
        return hasIceCream && hasDrink && hasSide;
    }

    public BigDecimal getDiscount() {
        if (hasDecemberCombo()) {
            return COMBO_DISCOUNT;
        }
        return BigDecimal.ZERO;
    }

    public BigDecimal getTotal() {
        return getSubtotal().subtract(getDiscount());
    }

    public String getDetails() {
        StringBuilder details = new StringBuilder();
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy  hh:mm a");

        details.append("────────────────────────────────────────────────\n");
        details.append("                   SugarPlum\n");
        details.append(String.format("            %s%n", orderTime.format(dateFormat)));
        details.append("────────────────────────────────────────────────\n\n");

        //EACH ITEM DESCRIBES ITSELF
        for (OrderItem item : items) {
            details.append(item.getDescription());
            details.append("\n");
        }

        details.append("------------------------------------------------\n");
        details.append(String.format("%-40s$%.2f%n", "Subtotal", getSubtotal()));
        if (hasDecemberCombo()) {
            details.append(String.format("%-44s-$%.2f%n", "December Combo Discount", getDiscount()));
        }
        details.append(String.format("%-40s$%.2f%n", "ORDER TOTAL", getTotal()));
        return details.toString();
    }
}
