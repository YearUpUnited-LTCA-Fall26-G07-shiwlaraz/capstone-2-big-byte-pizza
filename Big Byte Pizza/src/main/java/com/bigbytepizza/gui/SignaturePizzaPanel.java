package com.bigbytepizza.gui;

import com.bigbytepizza.model.SignaturePizza;
import com.bigbytepizza.service.Order;

import javax.swing.*;
import java.awt.*;

public class SignaturePizzaPanel extends JPanel {

    public SignaturePizzaPanel(Order order, OrderPanel orderPanel) {

        setLayout(new GridLayout(0, 1, 15, 15));
        setBackground(new Color(255, 239, 213));

        setBorder(BorderFactory.createEmptyBorder(
                30, 30, 30, 30
        ));

        JLabel titleLabel = new JLabel("Signature Pizzas");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        SignaturePizza margherita = SignaturePizza.margherita();
        SignaturePizza veggie = SignaturePizza.veggie();

        JLabel margheritaLabel = new JLabel(
                "Margherita - $" +
                        String.format("%.2f", margherita.getPrice())
        );

        margheritaLabel.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel margheritaDescription = new JLabel(
                "<html>12-inch Regular Crust<br>" +
                        "Mozzarella, Tomatoes, Basil<br>" +
                        "Marinara Sauce and Olive Oil</html>"
        );

        JButton margheritaButton = new JButton("Add Margherita");

        margheritaButton.setBackground(new Color(153, 27, 27));
        margheritaButton.setForeground(Color.WHITE);
        margheritaButton.setFont(new Font("Arial", Font.BOLD, 16));

        JLabel veggieLabel = new JLabel(
                "Veggie Pizza - $" +
                        String.format("%.2f", veggie.getPrice())
        );

        veggieLabel.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel veggieDescription = new JLabel(
                "<html>8-inch Regular Crust<br>" +
                        "Bell Peppers, Spinach, Olives, Onions<br>" +
                        "Mozzarella and Marinara Sauce</html>"
        );

        JButton veggieButton = new JButton("Add Veggie Pizza");

        veggieButton.setBackground(new Color(153, 27, 27));
        veggieButton.setForeground(Color.WHITE);
        veggieButton.setFont(new Font("Arial", Font.BOLD, 16));

        margheritaButton.addActionListener(e -> {

            SignaturePizza pizza = SignaturePizza.margherita();

            order.addProduct(pizza);
            orderPanel.refreshOrder();

            JOptionPane.showMessageDialog(
                    this,
                    pizza.getName() + " added successfully!" +
                            "\nPrice: $" +
                            String.format("%.2f", pizza.getPrice()) +
                            "\nOrder Total: $" +
                            String.format("%.2f", order.getTotalPrice())
            );
        });

        veggieButton.addActionListener(e -> {

            SignaturePizza pizza = SignaturePizza.veggie();

            order.addProduct(pizza);
            orderPanel.refreshOrder();

            JOptionPane.showMessageDialog(
                    this,
                    pizza.getName() + " added successfully!" +
                            "\nPrice: $" +
                            String.format("%.2f", pizza.getPrice()) +
                            "\nOrder Total: $" +
                            String.format("%.2f", order.getTotalPrice())
            );
        });

        add(titleLabel);

        add(margheritaLabel);
        add(margheritaDescription);
        add(margheritaButton);

        add(new JSeparator());

        add(veggieLabel);
        add(veggieDescription);
        add(veggieButton);
    }
}