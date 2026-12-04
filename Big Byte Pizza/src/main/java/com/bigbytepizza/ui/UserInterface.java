package com.bigbytepizza.ui;
import com.bigbytepizza.model.Drink;
import com.bigbytepizza.model.GarlicKnots;
import com.bigbytepizza.model.Pizza;
import com.bigbytepizza.model.Product;
import com.bigbytepizza.model.enums.*;
import com.bigbytepizza.service.Order;
import com.bigbytepizza.service.Receipt;

public class UserInterface {
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String CYAN = "\u001B[36m";
    private static final String WHITE = "\u001B[37m";
    private static final String BOLD = "\u001B[1m";
    private Order order;
    private Custom custom;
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
                case 1: startNewOrder(); break;
                case 2: viewPizzaMenu(); break;
                case 3: aboutUs(); break;
                case 0:
                    System.out.println(GREEN + "Thank you for visiting Big Byte Pizza!" + RESET);
                    System.out.println(YELLOW + "Big Flavors. Every Byte. See you again!" + RESET);
                    return;
                default: System.out.println(RED + "Invalid Selection" + RESET);
            }
        }
    }
    public void startNewOrder() {
        order = new Order();
        custom = new Custom(order);

        while (true) {
            custom.viewOrder();
            System.out.println(RED + "\n================================" + RESET);
            System.out.println(BOLD + YELLOW + "        START NEW ORDER" + RESET);
            System.out.println(RED + "================================" + RESET);
            System.out.println(GREEN + "[1]" + WHITE + " Add Pizza" + RESET);
            System.out.println(GREEN + "[2]" + WHITE + " Add Drink" + RESET);
            System.out.println(GREEN + "[3]" + WHITE + " Add Garlic Knots" + RESET);
            System.out.println(CYAN + "[4]" + WHITE + " View Current Order" + RESET);
            System.out.println(RED + "[5]" + WHITE + " Remove Item" + RESET);
            System.out.println(GREEN + "[6]" + WHITE + " Checkout" + RESET);
            System.out.println(GREEN + "[7] Add Signature Pizza" + RESET);;
            System.out.println(RED + "[0]" + WHITE + " Cancel Order" + RESET);
            System.out.println(RED + "================================" + RESET);
            int choice = Console.promptForInt(
                    YELLOW + "Enter your choice (0-7): " + RESET
            );
            switch (choice) {
                case 1:
                    while (true) {
                        custom.addPizza();
                        String anotherPizza = Console.promptForString(
                                GREEN + "Would you like to add another pizza? (Y/N)" + RESET);
                        while (!anotherPizza.equalsIgnoreCase("Y")
                                && !anotherPizza.equalsIgnoreCase("N")) {
                            System.out.println(RED + "Invalid Selection" + RESET);
                            anotherPizza = Console.promptForString(
                                    GREEN + "Please enter Y or N: " + RESET);
                        }
                        if (anotherPizza.equalsIgnoreCase("N")) {break;
                        }
                    }break;
                case 2:
                    while (true) {
                        custom.addDrink();
                        String anotherDrink = Console.promptForString(
                                GREEN + "Would you like to add another drink? (Y/N)" + RESET);
                        while (!anotherDrink.equalsIgnoreCase("Y")
                                && !anotherDrink.equalsIgnoreCase("N")) {
                            System.out.println(RED + "Invalid Selection" + RESET);
                            anotherDrink = Console.promptForString(
                                    GREEN + "Please enter Y or N: " + RESET);
                        }
                        if (anotherDrink.equalsIgnoreCase("N")) {
                            break;
                        }
                    }
                    break;
                case 3:
                    while (true) {
                        custom.addGarlicKnots();
                        String anotherGarlicKnots = Console.promptForString(
                                GREEN + "Would you like to add more garlic knots? (Y/N)" + RESET);
                        while (!anotherGarlicKnots.equalsIgnoreCase("Y")
                                && !anotherGarlicKnots.equalsIgnoreCase("N")) {
                            System.out.println(RED + "Invalid Selection" + RESET);
                            anotherGarlicKnots = Console.promptForString(
                                    GREEN + "Please enter Y or N: " + RESET);
                        }
                        if (anotherGarlicKnots.equalsIgnoreCase("N")) {break;
                        }
                    }
                    break;
                case 4: custom.viewOrder();break;
                case 5: custom.removeItems();break;
                case 6: if (custom.checkOut()) {return;
                    }break;
                case 7: custom.addSignaturePizza();break;
                case 0: {order.clearOrder();
                    System.out.println(RED + "Order cancelled." + RESET); return;
                }
                default: System.out.println(RED + "Invalid Selection" + RESET);
            }
        }
    }
    public void viewPizzaMenu() {

        System.out.println(CYAN + BOLD);
        System.out.println("================================================");
        System.out.println("              BIG BYTE PIZZA MENU");
        System.out.println("             Big Flavors. Every Byte.");
        System.out.println("================================================" + RESET);
        System.out.println(YELLOW + "\nCUSTOM PIZZA" + RESET);
        System.out.println("Personal (8 inches)                 $8.50");
        System.out.println("Medium   (12 inches)               $12.00");
        System.out.println("Large    (16 inches)               $16.50");
        System.out.println(YELLOW + "\nSIGNATURE PIZZAS" + RESET);
        System.out.println("Margherita Pizza                   $13.50");
        System.out.println("Veggie Pizza                        $9.25");
        System.out.println(YELLOW + "\nCRUST OPTIONS" + RESET);
        System.out.println("Thin | Regular | Thick | Cauliflower");
        System.out.println("Stuffed Crust                      +$2.99");
        System.out.println(YELLOW + "\nPREMIUM TOPPINGS" + RESET);

        System.out.printf("%-20s %8s %8s %8s%n",
                "Category", "Small", "Medium", "Large");

        System.out.printf("%-20s %8s %8s %8s%n",
                "Meat", "$1.00", "$2.00", "$3.00");

        System.out.printf("%-20s %8s %8s %8s%n",
                "Cheese", "$0.75", "$1.50", "$2.25");

        System.out.printf("%-20s %8s %8s %8s%n",
                "Extra Meat", "$0.50", "$1.00", "$1.50");

        System.out.printf("%-20s %8s %8s %8s%n",
                "Extra Cheese", "$0.30", "$0.60", "$0.90");
        System.out.println(YELLOW + "\nCOMPLIMENTARY OPTIONS" + RESET);
        System.out.println("Regular Toppings                    FREE");
        System.out.println("Sauces                              FREE");
        System.out.println("Sides                               FREE");
        System.out.println(YELLOW + "\nDRINKS" + RESET);
        System.out.println("Small                               $2.00");
        System.out.println("Medium                              $2.50");
        System.out.println("Large                               $3.00");
        System.out.println(YELLOW + "\nGARLIC KNOTS" + RESET);
        System.out.println("Garlic Knots (Each)                 $1.50");
        System.out.println(CYAN);
        System.out.println("================================================");
        System.out.println("          Thank you for choosing us!");
        System.out.println("================================================" + RESET);

        Console.promptForString("Press Enter to return to the main menu...");
    }
    public void aboutUs() {

        System.out.println(CYAN + BOLD);
        System.out.println("================================================");
        System.out.println("                   ABOUT US");
        System.out.println("                BIG BYTE PIZZA");
        System.out.println("             Big Flavors. Every Byte.");
        System.out.println("================================================" + RESET);

        System.out.println("\nWelcome to Big Byte Pizza!");

        System.out.println("We believe great pizza brings people together.");
        System.out.println("Our goal is to deliver delicious flavors and");
        System.out.println("give every customer the freedom to create");
        System.out.println("their perfect pizza.");

        System.out.println("\nFrom our signature pizzas to your own custom");
        System.out.println("creations, every bite is made your way.");

        System.out.println(YELLOW + "\nOUR MISSION" + RESET);
        System.out.println("Great food, affordable prices, and an enjoyable");
        System.out.println("ordering experience for everyone.");

        System.out.println(GREEN + "\nThank you for choosing Big Byte Pizza!");
        System.out.println("Life is better with pizza." + RESET);
        System.out.println(CYAN);
        System.out.println("================================================" + RESET);
        Console.promptForString("Press Enter to return to the main menu...");
    }

}
