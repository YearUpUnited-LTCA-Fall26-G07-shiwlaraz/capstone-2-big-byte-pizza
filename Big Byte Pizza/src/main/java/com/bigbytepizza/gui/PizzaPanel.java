package com.bigbytepizza.gui;

import com.bigbytepizza.model.Pizza;
import com.bigbytepizza.model.PizzaV2;
import com.bigbytepizza.service.Order;

import javax.swing.*;
import java.awt.*;

public class PizzaPanel extends JPanel {
    public PizzaPanel(Order order, OrderPanel orderPanel) {
        setLayout(new GridLayout(0,2,15,15));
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
        JComboBox<PizzaV2.Topping> toppingBox = new JComboBox<>(PizzaV2.Topping.values());

        JButton addButton = new JButton("Add to Order");
        addButton.setBackground(new Color(153, 27, 27));
        addButton.setForeground(Color.WHITE);
        addButton.setFont(new Font("Arial", Font.BOLD, 18));
        addButton.setPreferredSize(new Dimension(200, 45));

        addButton.setBackground(new Color(153, 27, 27));
        addButton.setForeground(Color.WHITE);

        add(nameLabel);
        add(nameField);
        add(sizeLabel);
        add(sizeBox);

        add(crustLabel);
        add(crustBox);

        add(crustLabel);
        add(crustBox);

        add(toppingLabel);
        add(toppingBox);

        add(stuffedLabel);
        add(stuffedBox);

        add(new JLabel(""));
        add(addButton);

        addButton.addActionListener(e -> {
            String name = nameField.getText();

            PizzaV2.PizzaSize size = (PizzaV2.PizzaSize) sizeBox.getSelectedItem();
            String crust = (String) crustBox.getSelectedItem();
            boolean stuffed = stuffedBox.isSelected();

            PizzaV2 pizza = new PizzaV2(
                    name, size, crust, stuffed
            );
            PizzaV2.Topping topping = (PizzaV2.Topping) toppingBox.getSelectedItem();
            if (topping != null ) {
                pizza.addTopping(topping);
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
