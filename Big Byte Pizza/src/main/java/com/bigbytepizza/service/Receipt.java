package com.bigbytepizza.service;

import com.bigbytepizza.model.*;

import java.io.*;
import java.time.format.DateTimeFormatter;
import com.bigbytepizza.model.Pizza;
import com.bigbytepizza.model.Topping;

public class Receipt {
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";
    private static final String PURPLE = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";
    private static final String WHITE = "\u001B[37m";
    private static final String BOLD = "\u001B[1m";

    public void showReceipt() {
        try {
            FileReader fr1 = new FileReader("receipt.csv");
            BufferedReader br1 = new BufferedReader(fr1);

            String line;
            while ((line = br1.readLine()) !=  null);
            System.out.println(line);

        } catch (IOException e) {
            System.out.println("Error reading receipt.");
        }
    }
    public void writeReceipt(Order order) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String filename =
                order.getLocalDateTime().format(formatter) + ".txt";

        File folder = new File("receipts");
        folder.mkdirs();

        try (BufferedWriter bw1 = new BufferedWriter(
                new FileWriter("receipts/" + filename))) {

            bw1.write(generateReceipt(order));

            System.out.println("Receipt saved successfully!");

        } catch (IOException e) {
            System.out.println("Error writing receipt: " + e.getMessage());
            e.printStackTrace();
        }

    }
    public String generateReceipt(Order order) {

        StringBuilder receipt = new StringBuilder();

        double subtotal = order.getTotalPrice();
        double tax = subtotal * 0.06;
        double total = subtotal + tax;

        receipt.append(YELLOW)
                .append("\n" + "========================================\n")
                .append(RESET);
        receipt.append(RED).append(BOLD)
                .append("            BIG BYTE PIZZA\n").append(RESET);
        receipt.append(YELLOW).
                append("        Big Flavor. Every Byte.\n").append(RESET);
        receipt.append(YELLOW)
                .append("========================================\n")
                .append(RESET);

        receipt.append("Order #: ")
                .append(order.getLocalDateTime().format(
                        DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))).append("\n");
        receipt.append("Date: ")
                .append(order.getLocalDateTime().format(
                        DateTimeFormatter.ofPattern("MM/dd/yyyy"))).append("\n");
        receipt.append("Time: ")
                .append(order.getLocalDateTime().format(
                        DateTimeFormatter.ofPattern("hh:mm a"))).append("\n");

        receipt.append("Order Type: TAKEOUT\n");

        receipt.append("----------------------------------------\n");

        receipt.append(String.format("%-29s %10s%n",
                "ITEM", "PRICE"));

        receipt.append("----------------------------------------\n");

        for (Product product : order.getProducts()) {

            int quantity = 1;
            if (product instanceof Drink) {
                Drink drink = (Drink) product;
                quantity = drink.getQuantity();

            } else if (product instanceof GarlicKnots) {
                GarlicKnots knots = (GarlicKnots) product;
                quantity = knots.getQuantity();
            }

            receipt.append(String.format("%-29s %10s%n",
                    quantity + " x " + product.getName(),
                    String.format("$%.2f", product.getPrice())));


            if (product instanceof PizzaV2) {
                PizzaV2 pizza = (PizzaV2) product;

                receipt.append("    Size: ")
                        .append(pizza.getSize()).append(" inches\n");

                receipt.append("    Crust: ")
                        .append(pizza.getCrust()).append("\n");

                receipt.append("    Stuffed Crust: ")
                        .append(pizza.isStuffedCrust() ? "Yes" : "No")
                        .append("\n");

                receipt.append("    Toppings:\n");

                for (PizzaV2.Topping topping : pizza.getToppings()) {
                    receipt.append("      - ")
                            .append(topping.getName()).append("\n");
                }
            }
        }
        receipt.append("----------------------------------------\n");
        receipt.append(String.format("%-29s %10s%n",
                "Subtotal", String.format("$%.2f", order.getTotalPrice())));
        receipt.append(String.format("%-29s %10s%n",
                "Sales Tax (6%)", String.format("$%.2f", tax)));
        receipt.append("----------------------------------------\n");
        receipt.append(String.format("%-29s %10s%n",
                "TOTAL", String.format("$%.2f", total)));
        receipt.append("========================================\n");
        receipt.append("       THANK YOU FOR YOUR ORDER!\n");
        receipt.append("     Fresh Pizza. Fresh Ingredients.\n");
        receipt.append("          Please Visit Us Again!\n");
        receipt.append("========================================\n");
        return receipt.toString();
    }
}
