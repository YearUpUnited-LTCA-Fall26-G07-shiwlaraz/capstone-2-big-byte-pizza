package com.bigbytepizza.gui;

import com.bigbytepizza.model.Product;
import com.bigbytepizza.service.Order;

import javax.swing.*;
import java.awt.*;

public class OrderPanel extends JPanel {
    private final Order order;
    private final JTextArea orderArea;
    private final JLabel totalLabel;
    public OrderPanel(Order order) {
        this.order = order;

        setLayout(new BorderLayout(10, 10));
        setPreferredSize(new Dimension(300, 600));
        setBackground(Color.WHITE);

        setBorder(BorderFactory.createEmptyBorder(
                15, 15, 15, 15
        ));
        JLabel titleLabel = new JLabel(
                "YOUR ORDER", SwingConstants.CENTER
        );
        titleLabel.setFont(
                new Font("Calibri", Font.BOLD, 24)
        );
        orderArea = new JTextArea();
        orderArea.setEditable(false);
        orderArea.setFont(
                new Font("Monospaced", Font.PLAIN, 14)
        );
        totalLabel = new JLabel("Subtotal: $0.00");
        totalLabel.setFont(
                new Font("Calibri", Font.BOLD, 22)
        );
        JButton removeButton = new JButton("Remove Item");

        removeButton.setBackground(new Color(153, 27, 27));
        removeButton.setForeground(Color.WHITE);
        removeButton.setFont(
                new Font("Arial", Font.BOLD, 16)
        );
        removeButton.addActionListener(e -> {
            if (order.getProducts().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Your order is empty!"
                );
                return;
            }
            String[] productNames = new String[order.getProducts().size()];

            for (int i = 0; i < productNames.length; i++) {
                Product product = order.getProducts().get(i);
                productNames[i] = (i + 1) + ". " +
                        product.getName() + " - $" +
                        String.format("%.2f", product.getPrice());
            }
            String selected = (String) JOptionPane.showInputDialog(
                    this,
                    "Select an item to remove:",
                    "Remove Product",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    productNames,
                    productNames[0]
            );

            if (selected != null) {

                for (int i = 0; i < productNames.length; i++) {

                    if (productNames[i].equals(selected)) {

                        Product product =
                                order.getProducts().get(i);

                        order.removeProduct(product);

                        break;
                    }
                }

                refreshOrder();
            }
        });

        JPanel bottomPanel = new JPanel(
                new GridLayout(2, 1, 5, 5)
        );

        bottomPanel.setBackground(Color.WHITE);

        bottomPanel.add(totalLabel);
        bottomPanel.add(removeButton);

        // Add components
        add(titleLabel, BorderLayout.NORTH);
        add(new JScrollPane(orderArea), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        refreshOrder();
    }

    public void refreshOrder() {

        orderArea.setText("");

        for (Product product : order.getProducts()) {

            orderArea.append(
                    product.getName() + "\n" +
                            String.format("$%.2f%n%n", product.getPrice())
            );
        }

        totalLabel.setText(
                String.format(
                        "Subtotal: $%.2f",
                        order.getTotalPrice()
                )
        );
    }
}