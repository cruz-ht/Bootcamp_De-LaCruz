package org.example;

import java.math.BigDecimal;
import java.util.Scanner;

public class UserInterface {
    //THEME COLORS
    private static final String RESET = "\u001B[0m";
    private static final String PINK = "\u001B[38;5;218m";      // soft pink for titles
    private static final String GOLD = "\u001B[38;5;180m";      // warm gold for accents
    private static final String SOFT = "\u001B[38;5;250m";      // light gray for hints
    private static final String BOLD = "\u001B[1m";

    private Order currentOrder;
    private Scanner scanner = new Scanner(System.in);


    //HOME SCREEN
    public void display() {
        String option = "";
        while (!option.equals("0")) {
            System.out.println(PINK + "\n\n               ୨ ୧" + RESET);
            System.out.println(PINK + BOLD + "        S U G A R P L U M" + RESET);
            System.out.println(GOLD + " I C E  C R E A M  P A R L O U R" + RESET);
            System.out.println(SOFT + "   a little scoop of sweetness" + RESET);
            System.out.println(GOLD + " · · · · · · · · · · · · · · · ·" + RESET + "\n");

            System.out.println(PINK + "   1 ୨୧ " + RESET + " New Order");
            System.out.println(PINK + "   0 ୨୧ " + RESET + " Exit\n");
            System.out.print(SOFT + "   Choose an option: " + RESET);
            option = scanner.nextLine().trim();

            switch (option) {
                case "1":
                    currentOrder = new Order();
                    orderScreen();
                    break;
                case "0":
                    System.out.println(PINK + "\n   Thank you for visiting SugarPlum!" + RESET);
                    break;
                default:
                    System.out.println(SOFT + "\n   That option isn't on our menu. Please try again!" + RESET);
            }
        }
    }

    private void orderScreen() {
        String option = "";
        while (!option.equals("0")) {
            System.out.println(PINK + BOLD + "\n\n             Y O U R  O R D E R" + RESET);
            System.out.println(GOLD + "       · · · · · · · · · · · · · · · ·" + RESET);


            System.out.println(GOLD + "\n       ┈┈┈┈┈┈┈┈┈┈┈┈  ୨୧  ┈┈┈┈┈┈┈┈┈┈┈┈" + RESET);
            System.out.println(SOFT + BOLD + "          D E C E M B E R  C O M B O" + RESET);
            System.out.println(SOFT + "             scoop + water + side" + RESET);
            System.out.println(PINK + "            = $1.00 off your order" + RESET);
            if (currentOrder.hasDecemberCombo()) {
                System.out.println(GOLD + "            ✓ combo unlocked! ୨୧" + RESET);
            }
            System.out.println(GOLD + "       ┈┈┈┈┈┈┈┈┈┈┈┈┈┈┈┈┈┈┈┈┈┈┈┈┈┈┈┈┈┈\n" + RESET);


            //current status message, what they have if not anything
            if (currentOrder.isEmpty()) {
                System.out.println(SOFT + "No scoops yet! Pick something delicious below!" + RESET);
            } else {
                for (OrderItem item : currentOrder.getItems()) {
                    System.out.println(item.getDescription());
                }
            }
            System.out.println(PINK + "\n   1 ୨୧ " + RESET + " Add Ice Cream");
            System.out.println(PINK + "   2 ୨୧ " + RESET + " Add Drink");
            System.out.println(PINK + "   3 ୨୧ " + RESET + " Add Side");
            System.out.println(PINK + "   4 ୨୧ " + RESET + " Checkout");
            System.out.println(PINK + "   0 ୨୧ " + RESET + " Cancel Order\n");
            System.out.print(SOFT + "   Choose an option: " + RESET);
            option = scanner.nextLine().trim();

            switch (option) {
                case "1":
                    addIceCream();
                    break;
                case "2":
                    addDrink();
                    break;
                case "3":
                    addSide();
                    break;
                case "4":
                    if (checkout()) {
                        return;
                    }
                    break;
                case "0":
                    currentOrder = null;
                    System.out.println(SOFT + "\n   Your order has been canceled." + RESET);
                    break;
                default:
                    System.out.println(SOFT + "\n   That option isn't on our menu. Please try again!" + RESET);
            }
        }
    }


    //SIZE HELPER FOR ITEMS
    private Size chooseSize() {
        while (true) {
            System.out.println(PINK + "\n   1 ୨୧ " + RESET + " Small");
            System.out.println(PINK + "   2 ୨୧ " + RESET + " Medium");
            System.out.println(PINK + "   3 ୨୧ " + RESET + " Large");
            System.out.println(PINK + "   0 ୨୧ " + RESET + " Go back");
            System.out.print(SOFT + "   Choose a size: " + RESET);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    return Size.SMALL;

                case "2":
                    return Size.MEDIUM;
                case "3":
                    return Size.LARGE;
                case "0":
                    return null;
                default:
                    System.out.println(SOFT + "   Please choose 1, 2, 3 or 0." + RESET);
            }
        }
    }

    //FLAVOR HELPER
    private String chooseFlavor() {
        while (true) {
            System.out.println(PINK + "\n   1 ୨୧ " + RESET + " Vanilla Bean");
            System.out.println(PINK + "   2 ୨୧ " + RESET + " Chocolate Fudge");
            System.out.println(PINK + "   3 ୨୧ " + RESET + " Strawberry Swirl");
            System.out.println(PINK + "   4 ୨୧ " + RESET + " Cinnamon Roll Swirl");
            System.out.println(PINK + "   0 ୨୧ " + RESET + " Go back");
            System.out.print(SOFT + "   Choose a flavor: " + RESET);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    return "Vanilla Bean";
                case "2":
                    return "Chocolate Fudge";
                case "3":
                    return "Strawberry Swirl";
                case "4":
                    return "Cinnamon Roll Swirl";
                case "0":
                    return null;
                default:
                    System.out.println(SOFT + "   Please choose 1, 2, 3, 4 or 0." + RESET);
            }
        }
    }

    //YES/NO HELPER
    private boolean askYesNo(String question) {
        while (true) {
            System.out.print(SOFT + "   " + question + " (yes/no): " + RESET);
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("yes") || answer.equals("y")) {
                return true;
            } else if (answer.equals("no") || answer.equals("n")) {
                return false;
            }
            System.out.println(SOFT + "   Please answer yes or no." + RESET);
        }
    }

    //TOPPING HELPER
    private void chooseToppings(IceCreamBuilder builder, Size size, ToppingOptions category, String[] names) {
        while (true) {
            //SHOW THE LIST (prices only for premium)
            for (int i = 0; i < names.length; i++) {
                String price = "";
                if (category.isPremium()) {
                    price = String.format(" (+$%.2f)", category.getPrice(size, false));
                }
                System.out.println(PINK + "   " + (i + 1) + " ୨୧ " + RESET + " " + names[i] + price);
            }
            System.out.println(PINK + "   0 ୨୧ " + RESET + " Done");
            System.out.print(SOFT + "   Choose one, or 0 when done: " + RESET);
            String choice = scanner.nextLine().trim();

            if (choice.equals("0")) {
                return;
            }
            //CHECK IT'S ON THE LIST
            int number;
            try {
                number = Integer.parseInt(choice);
            } catch (NumberFormatException e) {
                System.out.println(SOFT + "   Please enter a number from the list.\n" + RESET);
                continue;
            }
            if (number < 1 || number > names.length) {
                System.out.println(SOFT + "   Please enter a number from the list.\n" + RESET);
                continue;
            }
            String name = names[number - 1];
            builder.addTopping(new Topping(name, category, false));

            if (askYesNo("Would you like extra " + name + "?")) {
                builder.addTopping(new Topping(name, category, true));
                System.out.println(PINK + "   " + name + " + extra added ୨୧\n" + RESET);
            } else {
                System.out.println(PINK + "   " + name + " added ୨୧\n" + RESET);
            }
        }
    }

    //ANIMATION
    private void scoopingAnimation() {
        String[] steps = {"Scooping your order", "Gathering your sweet selections", "Adding a little Sugarplum magic"};

        try {
            for (String step : steps) {
                System.out.print(SOFT + "\n   " + step + RESET);
                for (int i = 0; i < 3; i++) {
                    Thread.sleep(400);
                    System.out.print(PINK + " ." + RESET);
                }
            }
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }


    private void addDrink() {
        System.out.println(PINK + BOLD + "\n\n      A D D  A  W A T E R" + RESET);
        System.out.println(GOLD + "    C H O O S E  A  S I Z E" + RESET);

        var usersSize = chooseSize();

        //GO BACK
        if (usersSize == null) {
            return;
        }
        var usersDrink = new Drink(usersSize, "Water");
        currentOrder.addItem(usersDrink);
        System.out.println(PINK + "\n   Your refreshing sip has been added ୨୧" + RESET);
    }

    private void addSide() {
        System.out.println(PINK + BOLD + "\n\n        A D D  A  S I D E" + RESET);
        System.out.println(GOLD + "  C H O O S E  Y O U R  S I D E" + RESET);

        while (true) {
            System.out.println(PINK + "\n   1 ୨୧ " + RESET + " Mini Soft Pretzel Bites ($2.50)");
            System.out.println(PINK + "   0 ୨୧ " + RESET + " Go back\n");
            System.out.print(SOFT + "   Choose a side: " + RESET);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    var usersSide = new Side("Mini Soft Pretzel Bites");
                    currentOrder.addItem(usersSide);
                    System.out.println(PINK + "\n   Warm pretzel bites added ୨୧" + RESET);
                    return;
                case "0":
                    return;
                default:
                    System.out.println(SOFT + "   Please choose 1 or 0." + RESET);
            }
        }
    }

    private void addIceCream() {
        System.out.println(PINK + BOLD + "\n\n      B U I L D  Y O U R  S C O O P" + RESET);
        var builder = new IceCreamBuilder();


        System.out.println(GOLD + "\n      S T E P  0 1  ·  F L A V O R" + RESET);
        System.out.println(SOFT + "          A TASTE OF SWEETNESS." + RESET);
        var usersFlavor = chooseFlavor();
        if (usersFlavor == null) {
            return;   //GO BACK: nothing added
        }
        builder.setFlavor(usersFlavor);


        System.out.println(GOLD + "\n         S T E P  0 2  ·  S I Z E" + RESET);
        System.out.println(SOFT + "  A little treat or a little indulgence?" + RESET);
        var usersSize = chooseSize();
        if (usersSize == null) {
            return;
        }
        builder.setSize(usersSize);

        //OUR UPGRADE
        System.out.println(GOLD + "\n               S T E P  0 3  ·  C U P  O R  B O W L" + RESET);
        builder.setWaffleBowl(askYesNo("Upgrade to a chocolate-dipped waffle bowl for $1.00?\n"));

        System.out.println(GOLD + "\n\n   S T E P  0 4  ·  M I X - I N S" + RESET);
        System.out.println(SOFT + "  Mix a little joy into your scoop!\n" + RESET);
        chooseToppings(builder, usersSize, ToppingOptions.MIX_INS, new String[]{
                "Cookie Dough Bites", "Brownie Bites", "Peanut Butter Cups",
                "Chocolate Truffle Pieces", "Crushed Oreo Pieces", "M&M's Pieces"});

        System.out.println(GOLD + "\n   S T E P  0 5  ·  B A K E R Y  T O P P I N G S" + RESET);
        System.out.println(SOFT + "       A little indulgence from our bakery.\n" + RESET);
        chooseToppings(builder, usersSize, ToppingOptions.BAKERY, new String[]{
                "Cinnamon Roll Pieces", "Cheesecake Bites", "Pie Crust Crumble", "Red Velvet Cake Pieces"});

        System.out.println(GOLD + "\n   S T E P  0 6  ·  T O P P I N G S" + RESET);
        System.out.println(SOFT + "     Let's add the little extras.\n" + RESET);
        chooseToppings(builder, usersSize, ToppingOptions.REGULAR, new String[]{
                "Rainbow Sprinkles", "Mini Marshmallows", "Chopped Peanuts", "Banana Slices",
                "Chocolate Sprinkles", "Maraschino Cherries", "Whipped Cream", "Chocolate Chips",
                "Cinnamon Sugar", "Crushed Waffle Cone Pieces"});

        System.out.println(GOLD + "\n   S T E P  0 7  ·  S W E E T  D R I Z Z L E S" + RESET);
        System.out.println(SOFT + "       A drizzle makes everything sweeter.\n" + RESET);
        chooseToppings(builder, usersSize, ToppingOptions.SAUCE, new String[]{
                "Hot Fudge", "Caramel", "Strawberry", "Chocolate Syrup", "Butterscotch", "Marshmallow"});

        System.out.println(GOLD + "\n   S T E P  0 8  ·  A C C O M P A N I M E N T S" + RESET);
        System.out.println(SOFT + "  Our ice cream accompaniments are complimentary.\n" + RESET);
        chooseToppings(builder, usersSize, ToppingOptions.REGULAR, new String[]{
                "Wafer Cookie", "Mini Sugar Cone Triangle"});

        //DONE build and add to the tray
        var usersIceCream = builder.build();
        currentOrder.addItem(usersIceCream);
        System.out.println(PINK + "\n   Your scoop has been added to the order!" + RESET);
    }

    private boolean checkout() {
        while (true) {

            if (currentOrder.isEmpty()) {
                System.out.println(SOFT + "\n   Your tray is empty! Add an ice cream, water or side first." + RESET);
                return false;
            }
            //SHOW THE FULL ORDER (refreshed after any removal)
            System.out.println(PINK + BOLD + "\n\n           C H E C K O U T" + RESET);
            System.out.println("\n" + currentOrder.getDetails());

            System.out.println(PINK + "   1 ୨୧ " + RESET + " Confirm Order");
            System.out.println(PINK + "   2 ୨୧ " + RESET + " Remove an Item");
            System.out.println(PINK + "   0 ୨୧ " + RESET + " Cancel Order\n");
            System.out.print(SOFT + "   Choose an option: " + RESET);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    new ReceiptManager().saveReceipt(currentOrder);
                    scoopingAnimation();
                    currentOrder = null;
                    System.out.println(PINK + "\n   Thank you! Your sweet treat is on its way" + RESET);
                    return true;
                case "2":
                    removeItem();
                    break;
                case "0":
                    currentOrder = null;
                    System.out.println(SOFT + "\n   Your order has been canceled." + RESET);
                    return true;
                default:
                    System.out.println(SOFT + "   Please choose 1, 2 or 0." + RESET);
            }
        }
    }

    private void removeItem() {
        var items = currentOrder.getItems();

        System.out.println(PINK + BOLD + "\n\n      R E M O V E  A N  I T E M" + RESET);

        while (true) {
            //SHOW EACH ITEM WITH A NUM
            for (int i = 0; i < items.size(); i++) {
                System.out.println(PINK + "\n   " + (i + 1) + " ୨୧ " + RESET);
                System.out.print(items.get(i).getDescription().indent(3));
            }
            System.out.println(PINK + "\n   0 ୨୧ " + RESET + " Go back");
            System.out.print(SOFT + "   Which item would you like to remove? " + RESET);
            String choice = scanner.nextLine().trim();

            if (choice.equals("0")) {
                return;
            }

            int number;
            try {
                number = Integer.parseInt(choice);
            } catch (NumberFormatException e) {
                System.out.println(SOFT + "   Please enter a number from the list." + RESET);
                continue;
            }
            if (number < 1 || number > items.size()) {
                System.out.println(SOFT + "   Please enter a number from the list." + RESET);
                continue;
            }

            currentOrder.removeItem(items.get(number - 1));
            System.out.println(PINK + "\n   Item removed from your order ୨୧" + RESET);
            return;
        }
    }

}