package com.bigbytepizza.gui;

import javax.swing.*;
import java.awt.*;
import com.bigbytepizza.service.Order;

public class MainFrame extends JFrame {
    private final Order order = new Order();
    public MainFrame() {
        setTitle("Big Byte Pizza");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel(
                "BIG BYTE PIZZA", SwingConstants.CENTER
        );

        title.setFont(new Font("Calibri", Font.BOLD, 36));
        title.setForeground(Color.WHITE);
        title.setBackground(new Color(153, 27, 27));
        title.setOpaque(true);
        title.setPreferredSize(new Dimension(1200, 100));

        add(title, BorderLayout.NORTH);

        JPanel navigationPanel = new JPanel(
                new GridLayout(1, 5, 10, 10)
        );
        navigationPanel.setBackground(new Color(255, 239, 213));
        navigationPanel.setPreferredSize(new Dimension(1200, 70));
        JButton pizzaButton = new JButton("Custom Pizza");
        JButton signatureButton = new JButton("Signature Pizzas");
        JButton drinkButton = new JButton("Drinks");
        JButton knotsButton = new JButton("Garlic Knots");
        JButton checkoutButton = new JButton("Checkout");
        JButton[] buttons = {
                pizzaButton,
                signatureButton,
                drinkButton,
                knotsButton,
                checkoutButton
        };
        for (JButton button : buttons) {

            button.setFont(new Font("Arial", Font.BOLD, 18));
            button.setBackground(new Color(153, 27, 27));
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);
        }
        checkoutButton.setBackground(new Color(21, 128, 61));
        navigationPanel.add(pizzaButton);
        navigationPanel.add(signatureButton);
        navigationPanel.add(drinkButton);
        navigationPanel.add(knotsButton);
        navigationPanel.add(checkoutButton);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(navigationPanel, BorderLayout.NORTH);
        JPanel contentPanel = new JPanel(new BorderLayout());
        centerPanel.add(contentPanel, BorderLayout.CENTER);
        OrderPanel orderPanel = new OrderPanel(order);
        orderPanel.setPreferredSize(new Dimension(380, 600));
        centerPanel.add(orderPanel, BorderLayout.EAST);
        JScrollPane pizzaScroll = new JScrollPane(
                new PizzaPanel(order, orderPanel)
        );
        pizzaScroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );
        pizzaScroll.getVerticalScrollBar().setUnitIncrement(16);
        contentPanel.add(pizzaScroll, BorderLayout.CENTER);
        pizzaButton.addActionListener(e -> {
            contentPanel.removeAll();
            JScrollPane scrollPane = new JScrollPane(
                    new PizzaPanel(order, orderPanel)
            );
            scrollPane.setVerticalScrollBarPolicy(
                    JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
            );
            scrollPane.getVerticalScrollBar().setUnitIncrement(16);
            contentPanel.add(scrollPane, BorderLayout.CENTER);
            contentPanel.revalidate();
            contentPanel.repaint();
        });

        signatureButton.addActionListener(e -> {
            contentPanel.removeAll();
            JScrollPane scrollPane = new JScrollPane(
                    new SignaturePizzaPanel(order, orderPanel)
            );
            scrollPane.setVerticalScrollBarPolicy(
                    JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
            scrollPane.getVerticalScrollBar().setUnitIncrement(16);
            contentPanel.add(scrollPane, BorderLayout.CENTER);
            contentPanel.revalidate();
            contentPanel.repaint();
        });
        drinkButton.addActionListener(e -> {
            contentPanel.removeAll();
            contentPanel.add(
                    new DrinkPanel(order, orderPanel), BorderLayout.NORTH
            );
            contentPanel.revalidate();
            contentPanel.repaint();
        });
        knotsButton.addActionListener(e -> {
            contentPanel.removeAll();
            contentPanel.add(new GarlicKnotsPanel(order, orderPanel), BorderLayout.NORTH
            );
            contentPanel.revalidate();
            contentPanel.repaint();
        });
        checkoutButton.addActionListener(e -> {
            if (order.getProducts().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Your order is empty!"
                );
                return;
            }
            contentPanel.removeAll();
            CheckoutPanel checkoutPanel = new CheckoutPanel(order, orderPanel);
            checkoutPanel.refreshCheckout();
            contentPanel.add(
                    checkoutPanel,
                    BorderLayout.CENTER
            );
            contentPanel.revalidate();
            contentPanel.repaint();
        });

        add(centerPanel, BorderLayout.CENTER);
        setVisible(true);
    }
}
