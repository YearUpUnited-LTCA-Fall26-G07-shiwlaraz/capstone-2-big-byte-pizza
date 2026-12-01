package com.bigbytepizza.gui;

import com.bigbytepizza.model.GarlicKnots;
import com.bigbytepizza.service.Order;

import javax.swing.*;
import java.awt.*;

public class GarlicKnotsPanel extends JPanel {
    public GarlicKnotsPanel(Order order , OrderPanel orderPanel){
        setLayout(new GridLayout(0,2,15,15));
        setBackground(new Color(255, 239, 213));
        setBorder(BorderFactory.createEmptyBorder(
                30,30,30,30
        ));
        JLabel sizeLabel = new JLabel("Select Size:");
        String[] sizes = {
                "Small",
                "Medium",
                "Large",
                "Extra Large"
        };
        JComboBox<String> sizeBox = new JComboBox<>(sizes);

        JLabel quantityLabel = new JLabel("Quantity");
        JSpinner quantitySpinner = new JSpinner(
                new SpinnerNumberModel(1,1,100,1)
        );

        JButton addButton = new JButton("Add to Order");
        addButton.setBackground(new Color(153,27,27));
        addButton.setForeground(Color.WHITE);
        addButton.setFont(new Font("Arial", Font.BOLD, 18));

        addButton.addActionListener(e ->{
            String size = (String) sizeBox.getSelectedItem();
            int quantity = (int) quantitySpinner.getValue();
            GarlicKnots knots = new GarlicKnots(
                    "Garlic Knots", size, quantity
            );
            order.addProduct(knots);
            orderPanel.refreshOrder();;

            JOptionPane.showMessageDialog(this,
                    "Garlic Knots added successfully!" +
                            "\nSize: " + size + "\nQuantity: " + quantity +
                            "\nPrice: " + String.format("%.2f", knots.getPrice())
            );

        });
        add(sizeLabel);
        add(sizeBox);
        add(quantityLabel);
        add(quantitySpinner);
        add(new JLabel(""));
        add(addButton);

    }
}
