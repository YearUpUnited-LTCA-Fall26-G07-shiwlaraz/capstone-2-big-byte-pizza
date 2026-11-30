package com.bigbytepizza.service;

import com.bigbytepizza.model.*;

import java.io.*;
import java.time.format.DateTimeFormatter;

public class Receipt {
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

        receipt.append("========================================\n");
        receipt.append("            BIG BYTE PIZZA\n");
        receipt.append("        Big Flavor. Every Byte.\n");
        receipt.append("========================================\n");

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

            receipt.append(String.format("%-29s %10s%n",
                    "1 x " + product.getName(),
                    String.format("$%.2f", product.getPrice())));

            if (product instanceof Pizza) {
                Pizza pizza = (Pizza) product;
                receipt.append("    Size: ").append(pizza.getSize()).append(" inches\n");
                receipt.append("    Crust: ").append(pizza.getCrust()).append("\n");
                receipt.append("    Toppings: ").append(pizza.getToppings()).append("\n");
            }
            if (product instanceof Pizza) {
                GarlicKnots knots = (GarlicKnots) product;
                receipt.append("    Size: ").append(knots.getSize()).append(" Size\n");
                receipt.append("    Quantity: ").append(knots.getQuantity()).append("Orders");

            }
            if (product instanceof Drink) {
                Drink drink = (Drink) product;
                receipt.append("    Size: ").append(drink.getSize()).append(" Size\n");
                receipt.append("    Quantity: ").append(drink.getQuantity()).append("Orders");

            }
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
}
