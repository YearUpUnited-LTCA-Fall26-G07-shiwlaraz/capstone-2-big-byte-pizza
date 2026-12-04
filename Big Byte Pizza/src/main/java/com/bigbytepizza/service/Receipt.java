package com.bigbytepizza.service;

import com.bigbytepizza.model.*;
import com.bigbytepizza.model.enums.*;
import com.bigbytepizza.model.enums.Topping;

import java.io.*;
import java.time.format.DateTimeFormatter;

public class Receipt {

    public void showReceipt(Order order) {
        System.out.println(generateReceipt(order));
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

        } catch (IOException e) {
            System.out.println("Error writing receipt: " + e.getMessage());
            return;
        }

        System.out.println("Receipt saved successfully!");
    }

    public String generateReceipt(Order order) {

        StringBuilder receipt = new StringBuilder();

        double subtotal = order.getTotalPrice();
        double tax = Math.round(subtotal * 0.06 * 100) / 100.0;
        double total = subtotal + tax;

        receipt.append("\n========================================\n");
        receipt.append("            BIG BYTE PIZZA\n");
        receipt.append("        Big Flavors. Every Byte.\n");
        receipt.append("========================================\n");

        receipt.append("Order #: ")
                .append(order.getLocalDateTime().format(
                        DateTimeFormatter.ofPattern("yyyyMMddHHmmss")))
                .append("\n");

        receipt.append("Date: ")
                .append(order.getLocalDateTime().format(
                        DateTimeFormatter.ofPattern("MM/dd/yyyy")))
                .append("\n");

        receipt.append("Time: ")
                .append(order.getLocalDateTime().format(
                        DateTimeFormatter.ofPattern("hh:mm a")))
                .append("\n");

        receipt.append("Order Type: TAKEOUT\n");
        receipt.append("----------------------------------------\n");

        receipt.append(String.format("%-29s %10s%n",
                "ITEM", "PRICE"));

        receipt.append("----------------------------------------\n");

        for (Product product : order.getProducts()) {

            int quantity = 1;

            String name = formatName(product.getName());

            if (product instanceof Pizza) {

                if (!name.toLowerCase().endsWith("pizza")) {
                    name += " Pizza";
                }

            } else if (product instanceof Drink) {

                Drink drink = (Drink) product;
                quantity = drink.getQuantity();

            } else if (product instanceof GarlicKnots) {

                GarlicKnots knots = (GarlicKnots) product;
                quantity = knots.getQuantity();
            }

            receipt.append(String.format("%-29s %10s%n",
                    quantity + " x " + name,
                    String.format("$%.2f", product.getPrice())));

            if (product instanceof Pizza) {

                Pizza pizza = (Pizza) product;

                receipt.append("    Size: ")
                        .append(pizza.getSize().getSize())
                        .append(" inches\n");

                receipt.append("    Crust: ")
                        .append(formatName(pizza.getCrust().name()))
                        .append("\n");

                receipt.append("    Stuffed Crust: ")
                        .append(pizza.isStuffedCrust() ? "Yes" : "No")
                        .append("\n");

                if (!pizza.getToppings().isEmpty()) {

                    receipt.append("    Toppings:\n");

                    for (Topping topping : pizza.getToppings()) {
                        receipt.append("      - ")
                                .append(topping.getName())
                                .append("\n");
                    }
                }

                if (!pizza.getExtraToppings().isEmpty()) {

                    receipt.append("    Extra Toppings:\n");

                    for (Topping topping : pizza.getExtraToppings()) {
                        receipt.append("      - ")
                                .append(topping.getName())
                                .append("\n");
                    }
                }

                if (!pizza.getSauces().isEmpty()) {

                    receipt.append("    Sauces:\n");

                    for (Sauce sauce : pizza.getSauces()) {
                        receipt.append("      - ")
                                .append(formatName(sauce.name()))
                                .append("\n");
                    }
                }

                if (!pizza.getSides().isEmpty()) {

                    receipt.append("    Sides:\n");

                    for (Side side : pizza.getSides()) {
                        receipt.append("      - ")
                                .append(side.getName())
                                .append("\n");
                    }
                }

            } else if (product instanceof Drink) {

                Drink drink = (Drink) product;

                receipt.append("    Size: ")
                        .append(formatName(drink.getSize()))
                        .append("\n");
            }

            receipt.append("\n");
        }

        receipt.append("----------------------------------------\n");

        receipt.append(String.format("%-29s %10s%n",
                "Subtotal", String.format("$%.2f", subtotal)));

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
    private String formatName(String name) {

        String[] words = name.replace("_", " ")
                .toLowerCase()
                .split("\\s+");

        StringBuilder formattedName = new StringBuilder();

        for (String word : words) {

            if (!word.isEmpty()) {
                formattedName.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
        }
        return formattedName.toString().trim();
    }
}