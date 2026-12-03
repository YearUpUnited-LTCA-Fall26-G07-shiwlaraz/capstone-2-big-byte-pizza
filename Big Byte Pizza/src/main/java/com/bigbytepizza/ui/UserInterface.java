package com.bigbytepizza.ui;

import com.bigbytepizza.service.Order;

public class UserInterface {
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String CYAN = "\u001B[36m";
    private static final String WHITE = "\u001B[37m";
    private static final String BOLD = "\u001B[1m";
    private Order order;
    public void display() {
        while (true) {
            System.out.println(RED + "\n================================" + RESET);
            System.out.println(BOLD + YELLOW + "        BIG BYTE PIZZA" + RESET);
            System.out.println(CYAN + "    Big Flavors. Every Byte." + RESET);
            System.out.println(RED + "================================" + RESET);

            System.out.println(GREEN + "[1]" + WHITE + " Start New Order" + RESET);
            System.out.println(GREEN + "[2]" + WHITE + " View Pizza Menu" + RESET);
            System.out.println(GREEN + "[3]" + WHITE + " About Us" + RESET);
            System.out.println(RED + "[0]" + WHITE + " Exit" + RESET);

            System.out.println(RED + "================================" + RESET);

            int choice = Console.promptForInt(
                    YELLOW + "Enter your choice (1, 2, 3, 0): " + RESET
            );
            switch (choice) {
                case 1:
                    startNewOrder();
                    break;
            }
        }
    }
    public void startNewOrder() {
        System.out.println(RED + "\n================================" + RESET);
        System.out.println(BOLD + YELLOW + "        START NEW ORDER" + RESET);
        System.out.println(RED + "================================" + RESET);

        System.out.println(GREEN + "[1]" + WHITE + " Add Pizza" + RESET);
        System.out.println(GREEN + "[2]" + WHITE + " Add Drink" + RESET);
        System.out.println(GREEN + "[3]" + WHITE + " Add Garlic Knots" + RESET);
        System.out.println(CYAN + "[4]" + WHITE + " View Current Order" + RESET);
        System.out.println(RED + "[5]" + WHITE + " Remove Item" + RESET);
        System.out.println(GREEN + "[6]" + WHITE + " Checkout" + RESET);
        System.out.println(RED + "[0]" + WHITE + " Cancel Order" + RESET);

        System.out.println(RED + "================================" + RESET);
        int choice = Console.promptForInt(
                YELLOW + "Enter your choice (0-6): " + RESET
        );
        switch (choice) {
            case 1:
                addPizza();
        }
    }
    public enum PizzaName {
        CHEESE, PEPPERONI, MARGHERITA, HAWAIIAN,
        MEAT_LOVERS, BBQ_CHICKEN, BUFFALO_CHICKEN, VEGGIE_LOVERS,
        SUPREME, FOUR_CHEESE, BIG_BYTE_SPECIAL, CUSTOM
    }
    public enum Crust {
        THIN, THICK, HAND_TOSSED, PAN, GLUTEN_FREE
    }
    public void addPizza() {
        System.out.println("\n----- PIZZA MENU -----");

        PizzaName[] pizzas = PizzaName.values();
        for (int i = 0; i < pizzas.length; i++) {
            System.out.println((i + 1) + ". " + pizzas[i]);
        }
        int choice = Console.promptForInt("Select your pizza");
        if (choice < 1 || choice > pizzas.length) {
            System.out.println("Invalid Selection");
            return;
        }
        PizzaName name = pizzas[choice - 1];
        System.out.println("Selected pizza: " + name);

        System.out.println("\n----- Crust MENU -----");
        Crust[] crusts =  Crust.values();
        for (int i= 1; i < crusts.length; i++) {
            System.out.print((i + 1) + ". " + crusts);
        }
        int crustChoice = Console.promptForInt("Select your crust");
        if (choice < 1 || crustChoice > crusts.length) {
            System.out.println("Invalid Selection");
            return;
        }
        Crust crust = crusts[crustChoice -1];
        System.out.println("Selected crust: " + crust);
    }
}
