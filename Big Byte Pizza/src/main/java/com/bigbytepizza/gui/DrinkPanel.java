package com.bigbytepizza.gui;

import com.bigbytepizza.model.Drink;
import com.bigbytepizza.service.Order;

import javax.swing.*;
import java.awt.*;

public class DrinkPanel extends JPanel {

    public DrinkPanel(Order order, OrderPanel orderPanel) {

        setLayout(new GridLayout(0, 2, 15, 15));
        setBackground(new Color(255, 239, 213));

        setBorder(BorderFactory.createEmptyBorder(
                30, 30, 30, 30
        ));

        JLabel drinkLabel = new JLabel("Select Drink:");

        String[] drinks = {
                "Coca-Cola",
                "Diet Coke",
                "Pepsi",
                "Sprite",
                "Fanta Orange",
                "Mountain Dew",
                "Lemonade",
                "Iced Tea"
        };

        JComboBox<String> drinkBox = new JComboBox<>(drinks);

        JLabel sizeLabel = new JLabel("Drink Size:");

        String[] sizes = {
                "Small",
                "Medium",
                "Large"
        };

        JComboBox<String> sizeBox = new JComboBox<>(sizes);

        JLabel quantityLabel = new JLabel("Quantity:");

        JSpinner quantitySpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 100, 1)
        );

        JButton addButton = new JButton("Add To Order");

        addButton.setBackground(new Color(153, 27, 27));
        addButton.setForeground(Color.WHITE);
        addButton.setFont(new Font("Arial", Font.BOLD, 18));

        addButton.addActionListener(e -> {

            String name = (String) drinkBox.getSelectedItem();
            String size = (String) sizeBox.getSelectedItem();
            int quantity = (int) quantitySpinner.getValue();

            Drink drink = new Drink(name, size, quantity);

            order.addProduct(drink);
            orderPanel.refreshOrder();

            JOptionPane.showMessageDialog(
                    this,
                    name + " added successfully!" +
                            "\nSize: " + size +
                            "\nQuantity: " + quantity +
                            "\nDrink Price: $" +
                            String.format("%.2f", drink.getPrice()) +
                            "\nOrder Total: $" +
                            String.format("%.2f", order.getTotalPrice())
            );
        });
        add(drinkLabel);
        add(drinkBox);

        add(sizeLabel);
        add(sizeBox);

        add(quantityLabel);
        add(quantitySpinner);

        add(new JLabel(""));
        add(addButton);
    }
}
