package com.bigbytepizza.gui;

import com.bigbytepizza.model.Pizza;
import com.bigbytepizza.model.enums.*;
import com.bigbytepizza.service.Order;

import javax.swing.*;
import java.awt.*;

public class PizzaPanel extends JPanel {

    public PizzaPanel(Order order, OrderPanel orderPanel) {

        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(3, 8, 3, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        setBackground(new Color(255, 239, 213));

        setBorder(BorderFactory.createEmptyBorder(
                30, 30, 30, 30));

        JLabel nameLabel = new JLabel("Pizza Name:");
        JTextField nameField = new JTextField("Custom Pizza");

        JLabel sizeLabel = new JLabel("Pizza Size:");
        JComboBox<PizzaSize> sizeBox =
                new JComboBox<>(PizzaSize.values());

        JLabel crustLabel = new JLabel("Crust:");
        JComboBox<Crust> crustBox =
                new JComboBox<>(Crust.values());

        JLabel stuffedLabel = new JLabel("Stuffed Crust:");
        JCheckBox stuffedBox = new JCheckBox("Yes (+$2.99)");

        JLabel toppingLabel = new JLabel("Toppings:");

        JPanel toppingsPanel = new JPanel(
                new GridLayout(0, 2, 5, 5)
        );

        Topping[] toppings = Topping.values();

        JCheckBox[] toppingBoxes = new JCheckBox[toppings.length];
        JCheckBox[] extraToppingBoxes = new JCheckBox[toppings.length];

        for (int i = 0; i < toppings.length; i++) {

            toppingBoxes[i] = new JCheckBox(
                    toppings[i].getName()
            );

            extraToppingBoxes[i] = new JCheckBox("Extra");

            toppingsPanel.add(toppingBoxes[i]);
            toppingsPanel.add(extraToppingBoxes[i]);
        }

        JScrollPane toppingsScroll = new JScrollPane(toppingsPanel);
        toppingsScroll.setPreferredSize(new Dimension(300, 180));

        JLabel sauceLabel = new JLabel("Sauces:");

        JPanel saucesPanel = new JPanel(
                new GridLayout(0, 2, 5, 5)
        );

        Sauce[] sauces = Sauce.values();
        JCheckBox[] sauceBoxes = new JCheckBox[sauces.length];

        for (int i = 0; i < sauces.length; i++) {

            sauceBoxes[i] = new JCheckBox(
                    sauces[i].name().replace("_", " ")
            );

            saucesPanel.add(sauceBoxes[i]);
        }

        JLabel sideLabel = new JLabel("Sides:");

        JPanel sidesPanel = new JPanel(
                new GridLayout(0, 2, 5, 5)
        );

        Side[] sides = Side.values();
        JCheckBox[] sideBoxes = new JCheckBox[sides.length];

        for (int i = 0; i < sides.length; i++) {

            sideBoxes[i] = new JCheckBox(
                    sides[i].getName() + " - FREE"
            );

            sidesPanel.add(sideBoxes[i]);
        }

        JButton addButton = new JButton("Add to Order");

        addButton.setBackground(new Color(153, 27, 27));
        addButton.setForeground(Color.WHITE);
        addButton.setFont(new Font("Arial", Font.BOLD, 18));
        addButton.setPreferredSize(new Dimension(200, 45));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        add(nameLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        add(sizeLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        add(sizeBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        add(crustLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        add(crustBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        add(stuffedLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        add(stuffedBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0;
        add(toppingLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        add(toppingsScroll, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0;
        add(sauceLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        add(saucesPanel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.weightx = 0;
        add(sideLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        add(sidesPanel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 7;
        add(addButton, gbc);

        addButton.addActionListener(e -> {

            String name = nameField.getText();

            PizzaSize size =
                    (PizzaSize) sizeBox.getSelectedItem();

            Crust crust =
                    (Crust) crustBox.getSelectedItem();

            boolean stuffed = stuffedBox.isSelected();

            Pizza pizza = new Pizza(name, size, crust, stuffed);

            for (int i = 0; i < toppingBoxes.length; i++) {

                if (toppingBoxes[i].isSelected()) {
                    pizza.addTopping(toppings[i]);
                }

                if (extraToppingBoxes[i].isSelected()) {
                    pizza.addExtraTopping(toppings[i]);
                }
            }

            for (int i = 0; i < sauceBoxes.length; i++) {

                if (sauceBoxes[i].isSelected()) {
                    pizza.addSauce(sauces[i]);
                }
            }

            for (int i = 0; i < sideBoxes.length; i++) {

                if (sideBoxes[i].isSelected()) {
                    pizza.addSide(sides[i]);
                }
            }

            order.addProduct(pizza);
            orderPanel.refreshOrder();

            JOptionPane.showMessageDialog(this,
                    pizza.getName() + " added successfully!" +
                            "\nPizza Price: $" +
                            String.format("%.2f", pizza.getPrice()) +
                            "\nOrder Total: $" +
                            String.format("%.2f", order.getTotalPrice())
            );
        });
    }
}
