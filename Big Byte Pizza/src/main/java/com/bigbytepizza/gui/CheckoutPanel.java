package com.bigbytepizza.gui;

import com.bigbytepizza.model.Product;
import com.bigbytepizza.service.Order;

import javax.swing.*;
import java.awt.*;

public class CheckoutPanel extends JPanel {

    public CheckoutPanel(Order order, OrderPanel orderPanel) {

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(255, 239, 213));

        setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20
        ));

        JLabel titleLabel = new JLabel(
                "Checkout", SwingConstants.CENTER
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));

        add(titleLabel, BorderLayout.NORTH);

        JTextArea summaryArea = new JTextArea();

        summaryArea.setEditable(false);
        summaryArea.setFont(new Font("Monospaced", Font.PLAIN, 16));

        for (Product product : order.getProducts()) {
            summaryArea.append(
                    product.getName() + "\n" +
                            String.format("$%.2f%n%n", product.getPrice())
            );
        }
        add(new JScrollPane(summaryArea), BorderLayout.CENTER);

        double subtotal = order.getTotalPrice();
        double tax = subtotal * 0.06;
        double total = subtotal + tax;

        JLabel subtotalLabel = new JLabel(
                String.format("Subtotal: $%.2f", subtotal)
        );

        JLabel taxLabel = new JLabel(
                String.format("Sales Tax (6%%): $%.2f", tax)
        );

        JLabel totalLabel = new JLabel(
                String.format("Total: $%.2f", total)
        );
        totalLabel.setFont(new Font("Arial", Font.BOLD, 24));
        JButton placeOrderButton = new JButton("Place Order");

        placeOrderButton.setBackground(new Color(21, 128, 61));
        placeOrderButton.setForeground(Color.WHITE);
        placeOrderButton.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel bottomPanel = new JPanel(
                new GridLayout(4, 1, 5, 5)
        );
        bottomPanel.setBackground(new Color(255, 239, 213));
        bottomPanel.add(subtotalLabel);
        bottomPanel.add(taxLabel);
        bottomPanel.add(totalLabel);
        bottomPanel.add(placeOrderButton);

        add(bottomPanel, BorderLayout.SOUTH);
    }
}
