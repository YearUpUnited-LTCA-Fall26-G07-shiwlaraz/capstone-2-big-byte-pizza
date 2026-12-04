package com.bigbytepizza.gui;

import com.bigbytepizza.service.Order;
import com.bigbytepizza.service.Receipt;

import javax.swing.*;
import java.awt.*;

public class CheckoutPanel extends JPanel {

    private Order order;
    private OrderPanel orderPanel;
    private Receipt receipt;
    private JTextArea receiptArea;

    public CheckoutPanel(Order order, OrderPanel orderPanel) {

        this.order = order;
        this.orderPanel = orderPanel;
        this.receipt = new Receipt();

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(255, 239, 213));

        setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20
        ));

        JLabel titleLabel = new JLabel("Checkout");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        receiptArea = new JTextArea();
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(receiptArea);

        JButton refreshButton = new JButton("View Receipt");
        JButton placeOrderButton = new JButton("Place Order");
        JButton cancelButton = new JButton("Cancel Order");

        placeOrderButton.setBackground(new Color(34, 139, 34));
        placeOrderButton.setForeground(Color.WHITE);

        cancelButton.setBackground(new Color(153, 27, 27));
        cancelButton.setForeground(Color.WHITE);

        refreshButton.setFont(new Font("Arial", Font.BOLD, 14));
        placeOrderButton.setFont(new Font("Arial", Font.BOLD, 14));
        cancelButton.setFont(new Font("Arial", Font.BOLD, 14));

        refreshButton.addActionListener(e -> {
            refreshCheckout();
        });

        placeOrderButton.addActionListener(e -> {

            if (order.getProducts().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Your order is empty!"
                );

            } else {

                int confirmation = JOptionPane.showConfirmDialog(
                        this,
                        "Would you like to confirm your order?",
                        "Confirm Order",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirmation == JOptionPane.YES_OPTION) {

                    receipt.writeReceipt(order);

                    JOptionPane.showMessageDialog(
                            this,
                            "Thank you for ordering from Big Byte Pizza!"
                    );

                    order.clearOrder();
                    orderPanel.refreshOrder();
                    refreshCheckout();
                }
            }
        });

        cancelButton.addActionListener(e -> {

            int confirmation = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to cancel your order?",
                    "Cancel Order",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmation == JOptionPane.YES_OPTION) {

                order.clearOrder();
                orderPanel.refreshOrder();
                refreshCheckout();

                JOptionPane.showMessageDialog(
                        this,
                        "Order cancelled successfully."
                );
            }
        });

        JPanel buttonPanel = new JPanel(
                new GridLayout(1, 3, 10, 10)
        );

        buttonPanel.setBackground(new Color(255, 239, 213));

        buttonPanel.add(refreshButton);
        buttonPanel.add(placeOrderButton);
        buttonPanel.add(cancelButton);

        add(titleLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshCheckout();
    }

    public void refreshCheckout() {

        if (order.getProducts().isEmpty()) {

            receiptArea.setText("Your order is empty.");

        } else {

            receiptArea.setText(receipt.generateReceipt(order));
            receiptArea.setCaretPosition(0);
        }
    }
}