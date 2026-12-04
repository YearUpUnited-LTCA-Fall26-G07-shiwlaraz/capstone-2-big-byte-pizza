package com.bigbytepizza.ui;

import com.bigbytepizza.model.*;
import com.bigbytepizza.model.enums.*;
import com.bigbytepizza.model.enums.Topping;
import com.bigbytepizza.service.Order;
import com.bigbytepizza.service.Receipt;

public class Custom {
    private final Order order;
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BOLD = "\u001B[1m";

    public Custom(Order order) {this.order = order;}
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
        System.out.println(RED + "================================" + RESET);
        int sizeChoice = Console.promptForInt("Enter size from (8, 12, 16 inches");
        while (sizeChoice != 8 && sizeChoice != 12 && sizeChoice != 16) {
            System.out.println(RED + "Invalid Size. Please try again." + RESET);
            sizeChoice = Console.promptForInt(
                    "Enter size (8, 12, 16 inches): ");
        }
        PizzaSize size;
        if (sizeChoice == 8) {size = PizzaSize.SMALL;
        } else if (sizeChoice == 12) {size = PizzaSize.MEDIUM;
        } else if (sizeChoice == 16) {size = PizzaSize.LARGE;
        } else {System.out.println("Invalid Size");
            System.out.println(RED + "================================" + RESET);return;
        }
        System.out.println(RED + "================================" + RESET);
        System.out.println("\n----- Crust MENU -----");
        Crust[] crusts =  Crust.values();
        for (int i= 0; i < crusts.length; i++) {
            System.out.print((i + 1) + "." + crusts[i] + " ");
        }
        int crustChoice = Console.promptForInt("\nSelect your crust: ");
        if (choice < 1 || crustChoice > crusts.length) {
            System.out.println("Invalid Selection");return;
        }
        Crust crust = crusts[crustChoice -1];
        System.out.println("Selected crust: " + crust);
        System.out.println(RED + "================================" + RESET);
        String stuffedChoice = Console.promptForString(
                "Would you like stuffed crust for an additional $2.99? (Y/N)"
        );
        System.out.println(RED + "================================" + RESET);
        boolean stuffedCrust;
        if (stuffedChoice.equalsIgnoreCase("Y")) {
            stuffedCrust = true;
        } else if (stuffedChoice.equalsIgnoreCase("N")) {
            stuffedCrust = false;
        } else {System.out.println("Invalid Selection");return;
        }
        Pizza pizza = new Pizza(name.name().replace("_", " "), size, crust, stuffedCrust);
        String toppingChoice = Console.promptForString(
                "Would you like to add toppings? (Y/N): ");
        if (toppingChoice.equalsIgnoreCase("Y")) {
            addToppings(pizza);}
        if (!pizza.getToppings().isEmpty()) {
            String extraChoice = Console.promptForString(
                    "Would you like any extra toppings? (Y/N): ");
            if (extraChoice.equalsIgnoreCase("Y")) {
                addExtraToppings(pizza);}
        }
        String sauceChoice = Console.promptForString(
                "Would you like to add any sauces? (Y/N): ");
        if (sauceChoice.equalsIgnoreCase("Y")) {
            addSauces(pizza);}
        String sideChoice = Console.promptForString(
                "Would you like any complimentary sides? (Y/N): ");
        if (sideChoice.equalsIgnoreCase("Y")) {
            addSides(pizza);
        }
        System.out.printf("Pizza price: $%.2f%n", pizza.getPrice());
        System.out.printf("Pizza price: $%.2f%n", pizza.getPrice());
        String addChoice = Console.promptForString("Would you like to add the pizza to the order? Y/N");
        System.out.println(RED + "================================" + RESET);
        if (addChoice.equalsIgnoreCase("Y")) {
            order.addProduct(pizza);
            System.out.println("Pizza added successfully!");
            System.out.printf("Current order total: $%.2f%n", order.getTotalPrice());
        } else if (addChoice.equalsIgnoreCase("N")) {
            System.out.println("Pizza cancelled.");
        } else {
            System.out.println("Invalid Selection");}
    }
    public void addToppings(Pizza piz) {
        Topping[] toppings = Topping.values();
        while (true) {
            System.out.println(RED + "\n----- TOPPING MENU -----" + RESET);
            for (int i = 0; i < toppings.length; i++) {
                System.out.printf("%d. %-20s %-10s $%.2f%n",
                        i + 1, toppings[i].getName(),
                        toppings[i].getCategory(),
                        toppings[i].getPrice(piz.getSize()));}
            System.out.println("0. Done");
            int choice = Console.promptForInt("Select your topping: ");
            if (choice == 0) {break;}
            if (choice < 1 || choice > toppings.length) {
                System.out.println(RED + "Invalid Selection" + RESET);continue;
            }
            Topping topping = toppings[choice - 1];
            if (piz.getToppings().contains(topping)) {
                System.out.println(YELLOW + "Topping already added." + RESET);
            } else {
                piz.addTopping(topping);
                System.out.println(GREEN + topping.getName()
                        + " added successfully!" + RESET);
            }
        }
    }
    public void addExtraToppings(Pizza piz) {
        while (true) {
            if (piz.getToppings().isEmpty()) {
                System.out.println("Please add toppings first.");
                return;
            }
            System.out.println("\n----- EXTRA TOPPINGS MENU -----");
            for (int i = 0; i < piz.getToppings().size(); i++) {
                Topping topping = piz.getToppings().get(i);
                System.out.printf("%d. %-20s $%.2f%n",
                        i + 1,
                        topping.getName(),
                        topping.getExtraPrice(piz.getSize()));
            }
            System.out.println("0. Done");
            int choice = Console.promptForInt("Select extra topping:");
            if (choice == 0) {
                return;
            }
            if (choice < 1 || choice > piz.getToppings().size()) {
                System.out.println("Invalid Selection");
                continue;
            }
            Topping topping = piz.getToppings().get(choice - 1);
            if (piz.getExtraToppings().contains(topping)) {
                System.out.println("Extra topping already added.");
                continue;
            }
            piz.addExtraTopping(topping);
            System.out.println("Extra " + topping.getName()
                    + " added successfully!");
        }
    }
    public void addSauces(Pizza piz) {
        Sauce[] sauces = Sauce.values();
        while (true) {
            System.out.println(RED + "\n----- SAUCE MENU -----" + RESET);
            for (int i = 0; i < sauces.length; i++) {
                System.out.println((i + 1) + ". " +
                        sauces[i].name().replace("_", " ") + " - FREE");
            }
            System.out.println("0. Done");
            int choice = Console.promptForInt("Select your sauce: ");
            if (choice == 0) {break;}
            if (choice < 1 || choice > sauces.length) {
                System.out.println(RED + "Invalid Selection" + RESET);continue;
            }
            Sauce sauce = sauces[choice - 1];
            if (piz.getSauces().contains(sauce)) {
                System.out.println(YELLOW + "Sauce already added." + RESET);
            } else {piz.addSauce(sauce);
                System.out.println(GREEN + sauce.name().replace("_", " ")
                        + " added successfully!" + RESET);
            }
        }
    }
    public void addSides(Pizza piz) {
        Side[] sides = Side.values();
        while (true) {
            System.out.println(RED + "\n----- SIDE MENU -----" + RESET);
            for (int i = 0; i < sides.length; i++) {
                System.out.println((i + 1) + ". " + sides[i].getName() + " - FREE");
            }
            System.out.println("0. Done");
            int choice = Console.promptForInt("Select your side: ");
            if (choice == 0) {break;}
            if (choice < 1 || choice > sides.length) {
                System.out.println(RED + "Invalid Selection" + RESET);
                continue;}
            Side side = sides[choice - 1];
            if (piz.getSides().contains(side)) {
                System.out.println(YELLOW + "Side already added." + RESET);
            } else {
                piz.addSide(side);
                System.out.println(GREEN + side.getName() + " added successfully!" + RESET);
            }
        }
    }
    public void addDrink() {
        System.out.println("\n----- DRINK MENU -----");
        DrinkName[] drinks = DrinkName.values();
        for (int i = 0; i < drinks.length; i++) {
            System.out.println((i + 1) + ". " +
                    drinks[i].name().replace("_", " "));
        } int choice = Console.promptForInt("Select your drink: ");
        if (choice < 1 || choice > drinks.length) {
            System.out.println("Invalid Selection");
            return;
        }
        DrinkName name = drinks[choice - 1];
        System.out.println("Selected drink: " + name);
        int quantity = Console.promptForInt("How many" + name + " you want?");
        if (quantity < 1) {
            System.out.println("Invalid Quantity");return;
        }
        int sizeChoice = Console.promptForInt("Enter 1 for Small, 2 for Medium and 3 for large");
        DrinkSize size;
        if ( sizeChoice == 1) {size = DrinkSize.SMALL;}
        else if (sizeChoice == 2) {size = DrinkSize.MEDIUM;}
        else if (sizeChoice == 3) {size = DrinkSize.LARGE;}
        else{
            System.out.println("Invalid Selection");
            return;
        }
        String addOption = Console.promptForString("Would you like to add drink to cart (Y/N?");
        if (addOption.equalsIgnoreCase("Y")) {
            Drink drink = new Drink(name.name().replace("_", " "), size.name(), quantity);
            order.addProduct(drink);
            System.out.println(GREEN + "Drink added successfully!" + RESET);
            System.out.printf("Drink total: $%.2f%n", drink.getPrice());

        } else {
            System.out.println("Product not added to cart");
        }
    }
    public void addGarlicKnots() {
        int quantity = Console.promptForInt("How many garlic knots would you like?");
        if (quantity < 1) {
            System.out.println("Invalid Quantity");
            return;
        }
        GarlicKnots knots = new GarlicKnots("Garlic Knots", quantity);
        System.out.printf("Garlic Knots total: $%.2f%n", knots.getPrice());
        String addOption = Console.promptForString(
                "Would you like to add Garlic Knots to your order? (Y/N)");
        if (addOption.equalsIgnoreCase("Y")) {
            order.addProduct(knots);
            System.out.println(GREEN + "Garlic Knots added successfully!" + RESET);
        } else if (addOption.equalsIgnoreCase("N")) {
            System.out.println("Garlic Knots cancelled.");
        } else {System.out.println("Invalid Selection");}
    }
    public void viewOrder() {
        System.out.println(RED + "\n================================" + RESET);
        System.out.println(BOLD + YELLOW + "        CURRENT ORDER" + RESET);
        System.out.println(RED + "================================" + RESET);
        if (order == null || order.getProducts().isEmpty()) {
            System.out.println("Your order is empty.");return;
        }
        int count = 1;
        for (Product pro : order.getProducts()) {
            int quantity = 1;
            if (pro instanceof Drink drink) {
                quantity = drink.getQuantity();
            } else if (pro instanceof GarlicKnots knots) {
                quantity = knots.getQuantity();}
            System.out.printf("%d. %dx %-20s $%.2f%n",
                    count, quantity, pro.getName(), pro.getPrice());
            count++;
        }
    }
    public void removeItems() {
        if (order == null || order.getProducts().isEmpty()) {
            System.out.println("Your order is empty.");
            return;
        }
        viewOrder();
        int choice = Console.promptForInt("Enter Item number to remove (0 to cancel) ");
        while (choice < 0 || choice > order.getProducts().size()) {
            System.out.println(RED + "Invalid Selection" + RESET);
            choice = Console.promptForInt(
                    "Enter the item number to remove: ");
        }
        if (choice == 0) {return;}
        Product pro = order.getProducts().get(choice - 1);
        order.removeProduct(pro);
        System.out.println(GREEN + pro.getName()
                + " removed successfully!" + RESET);
        viewOrder();
    }
    public boolean checkOut() {
        if (order == null || order.getProducts().isEmpty()) {
            System.out.println("Your order is empty.");
            return false;}
        Receipt receipt = new Receipt();
        receipt.showReceipt(order);
        String choice = Console.promptForString(
                "Would you like to confirm your order? (Y/N): ");
        while (!choice.equalsIgnoreCase("Y")
                && !choice.equalsIgnoreCase("N")) {
            System.out.println(RED + "Invalid Selection" + RESET);
            choice = Console.promptForString("Please enter Y or N: ");}
        if (choice.equalsIgnoreCase("Y")) {
            receipt.writeReceipt(order);
            System.out.println(GREEN + "Thank you for choosing Big Byte Pizza!" + RESET);
        } else {
            System.out.println(YELLOW + "Order cancelled." + RESET);
        }
        order.clearOrder();return true;
    }
    public void addSignaturePizza() {
        System.out.println(RED + "\n----- SIGNATURE PIZZA MENU -----" + RESET);
        System.out.println("1. Margherita Pizza - $13.50");
        System.out.println("2. Veggie Pizza - $9.25");
        System.out.println("0. Cancel");
        int choice = Console.promptForInt("Select your signature pizza: ");
        Pizza piz;
        if (choice == 1) {piz = SignaturePizza.margherita();
        } else if (choice == 2) {piz = SignaturePizza.veggie();
        } else if (choice == 0) {return;
        } else {System.out.println(RED + "Invalid Selection" + RESET);
            return;
        }
        System.out.println("Selected pizza: " + piz.getName());
        System.out.println("Size: " + piz.getSize().getSize() + " inches");
        System.out.println("Crust: " + piz.getCrust());
        System.out.println("Toppings: " + piz.getToppings());
        System.out.println("Sauces: " + piz.getSauces());
        System.out.printf("Pizza price: $%.2f%n", piz.getPrice());
        String choiceCustomize = Console.promptForString(
                "Would you like to customize your signature pizza? (Y/N): ");
        if (choiceCustomize.equalsIgnoreCase("Y")) {
            customizeSignaturePizza(piz);
        }
        System.out.printf("Final pizza price: $%.2f%n", piz.getPrice());
        String addChoice = Console.promptForString(
                "Would you like to add this pizza to your order? (Y/N): ");
        if (addChoice.equalsIgnoreCase("Y")) {
            order.addProduct(piz);
            System.out.println(GREEN + "Signature pizza added successfully!" + RESET);
        }
    }
    public void removeToppings(Pizza piz) {
        while (true) {
            if (piz.getToppings().isEmpty()) {
                System.out.println("No toppings to remove.");return;
            }
            System.out.println("\n----- REMOVE TOPPINGS -----");
            for (int i = 0; i < piz.getToppings().size(); i++) {
                System.out.println((i + 1) + ". " + piz.getToppings().get(i).getName());
            }
            System.out.println("0. Done");
            int choice = Console.promptForInt("Select topping to remove: ");
            if (choice == 0) {
                return;
            }
            if (choice < 1 || choice > piz.getToppings().size()) {
                System.out.println(RED + "Invalid Selection" + RESET);continue;}
            Topping topping = piz.getToppings().get(choice - 1);
            piz.removeTopping(topping);
            System.out.println(GREEN + topping.getName()
                    + " removed successfully!" + RESET);
        }
    }
    public void customizeSignaturePizza(Pizza piz) {
        while (true) {
            System.out.println(RED + "\n----- CUSTOMIZE SIGNATURE PIZZA -----" + RESET);
            System.out.println("1. Add Toppings");
            System.out.println("2. Remove Toppings");
            System.out.println("3. Add Extra Toppings");
            System.out.println("4. Add Sauces");
            System.out.println("5. Add Sides");
            System.out.println("0. Finish Customization");
            System.out.printf("Current pizza price: $%.2f%n", piz.getPrice());
            int choice = Console.promptForInt("Enter your selection: ");
            switch (choice) {
                case 1 -> addToppings(piz);
                case 2 -> removeToppings(piz);
                case 3 -> addExtraToppings(piz);
                case 4 -> addSauces(piz);
                case 5 -> addSides(piz);
                case 0 -> {return;}
                default -> System.out.println(RED + "Invalid Selection" + RESET);
            }
        }
    }
}