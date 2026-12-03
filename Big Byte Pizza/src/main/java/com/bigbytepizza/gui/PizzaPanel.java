package com.bigbytepizza.gui;

import com.bigbytepizza.model.Pizza;
import com.bigbytepizza.model.PizzaV2;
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

        JLabel sizeLabel = new JLabel("Pizza Size");
        JComboBox<PizzaV2.PizzaSize> sizeBox = new JComboBox<>(PizzaV2.PizzaSize.values());

        JLabel crustLabel = new JLabel("Crust");
        String[] crusts = {"Thin", "Thick", "Hand Toasted"};
        JComboBox<String> crustBox = new JComboBox<>(crusts);

        JLabel stuffedLabel = new JLabel("Stuffed Crust:");
        JCheckBox stuffedBox = new JCheckBox("Yes");

        JLabel toppingLabel = new JLabel("Toppings:");

        JPanel toppingsPanel = new JPanel(
                new GridLayout(0, 2, 5, 5)
        );

        PizzaV2.Topping[] toppings = PizzaV2.Topping.values();

        JCheckBox[] toppingBoxes = new JCheckBox[toppings.length];

        for (int i = 0; i < toppings.length; i++) {
            toppingBoxes[i] = new JCheckBox(
                    toppings[i].getName()
            );

            toppingsPanel.add(toppingBoxes[i]);
        }

        JScrollPane toppingsScroll = new JScrollPane(toppingsPanel);
        toppingsScroll.setPreferredSize(new Dimension(300, 150));

        JLabel sideLabel = new JLabel("Sides");
        JPanel sidesPanel = new JPanel(
                new GridLayout(0,2,5,5)
        );
        PizzaV2.Side[] sides = PizzaV2.Side.values();
        JCheckBox[] sideBoxes = new JCheckBox[sides.length];

        for (int i = 0; i < sides.length; i++) {
             sideBoxes[i] = new JCheckBox(
                     sides[i].getName() + " - $" +
                             String.format("%.2f", sides[i].getPrice())
             );
            sidesPanel.add(sideBoxes[i]);


        }
        JScrollPane sidesScroll = new JScrollPane(sidesPanel);
        sidesScroll.setPreferredSize(new Dimension(300, 120));


        JButton addButton = new JButton("Add to Order");
        addButton.setBackground(new Color(153, 27, 27));
        addButton.setForeground(Color.WHITE);
        addButton.setFont(new Font("Arial", Font.BOLD, 18));
        addButton.setPreferredSize(new Dimension(200, 45));

        addButton.setBackground(new Color(153, 27, 27));
        addButton.setForeground(Color.WHITE);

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
        add(sideLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        add(sidesScroll, gbc);

        gbc.gridx = 1;
        gbc.gridy = 6;
        add(addButton, gbc);

        addButton.addActionListener(e -> {
            String name = nameField.getText();

            PizzaV2.PizzaSize size = (PizzaV2.PizzaSize) sizeBox.getSelectedItem();
            String crust = (String) crustBox.getSelectedItem();
            boolean stuffed = stuffedBox.isSelected();

            PizzaV2 pizza = new PizzaV2(
                    name, size, crust, stuffed
            );
            for (int i = 0; i < toppingBoxes.length; i++) {
                if (toppingBoxes[i].isSelected()) {
                    pizza.addTopping(toppings[i]);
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
