package org.example;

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
                    break;
                case "0":
                    System.out.println(PINK + "\n   Thank you for visiting SugarPlum! ୨୧" + RESET);
                    break;
                default:
                    System.out.println(SOFT + "\n   That option isn't on our menu. Please try again!" + RESET);
            }
        }
    }

}
