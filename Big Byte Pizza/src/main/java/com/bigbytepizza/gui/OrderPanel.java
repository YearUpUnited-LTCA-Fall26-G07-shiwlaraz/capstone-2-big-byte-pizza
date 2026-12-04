package com.bigbytepizza.gui;

import com.bigbytepizza.model.*;
import com.bigbytepizza.service.Order;

import javax.swing.*;
import java.awt.*;

public class OrderPanel extends JPanel {

    private Order order;
    private DefaultListModel<String> listModel;
    private JList<String> orderList;
    private JLabel totalLabel;

    public OrderPanel(Order order) {

        this.order = order;

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(255, 239, 213));

        setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20
        ));

        JLabel titleLabel = new JLabel("Current Order");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        listModel = new DefaultListModel<>();

        orderList = new JList<>(listModel);
        orderList.setFont(new Font("Arial", Font.PLAIN, 15));
        orderList.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(orderList);

        totalLabel = new JLabel("Subtotal: $0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 20));

        JButton removeButton = new JButton("Remove Selected Item");

        removeButton.setBackground(new Color(153, 27, 27));
        removeButton.setForeground(Color.WHITE);
        removeButton.setFont(new Font("Arial", Font.BOLD, 15));

        removeButton.addActionListener(e -> {

            int selectedIndex = orderList.getSelectedIndex();

            if (selectedIndex == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select an item to remove."
                );

            } else {

                Product product = order.getProducts()
                        .get(selectedIndex);

                order.removeProduct(product);

                refreshOrder();
            }
        });

        JPanel bottomPanel = new JPanel(
                new GridLayout(2, 1, 10, 10)
        );

        bottomPanel.setBackground(new Color(255, 239, 213));

        bottomPanel.add(totalLabel);
        bottomPanel.add(removeButton);

        add(titleLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        refreshOrder();
    }

    public void refreshOrder() {

        listModel.clear();

        for (Product product : order.getProducts()) {

            String item = "";

            if (product instanceof Pizza) {

                Pizza pizza = (Pizza) product;

                item = "1 x " + pizza.getName() +
                        " (" + pizza.getSize().getSize() +
                        " inches)";

            } else if (product instanceof Drink) {

                Drink drink = (Drink) product;

                item = drink.getQuantity() + " x " +
                        drink.getName() +
                        " (" + drink.getSize() + ")";

            } else if (product instanceof GarlicKnots) {

                GarlicKnots knots = (GarlicKnots) product;

                item = knots.getQuantity() + " x " +
                        knots.getName();

            } else {

                item = product.getName();
            }

            item += " - $" +
                    String.format("%.2f", product.getPrice());

            listModel.addElement(item);
        }

        totalLabel.setText(
                "Subtotal: $" +
                        String.format("%.2f", order.getTotalPrice())
        );
    }
}