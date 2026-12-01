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
        setLayout(new BorderLayout(10,10));
        setPreferredSize(new Dimension(300, 600));
        setBackground(Color.WHITE);

        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("YOUR ORDER");
        title.setFont(new Font("Calibri", Font.BOLD, 24));
        orderArea  = new JTextArea();
        orderArea.setEditable(false);
        orderArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        totalLabel = new JLabel("Total Order:  $0.00" );
        totalLabel.setFont(new Font("Calibri", Font.BOLD, 22));

        add(title, BorderLayout.NORTH);
        add (new JScrollPane(orderArea), BorderLayout.CENTER);
        add(totalLabel, BorderLayout.SOUTH);
        refreshOrder();

    }
    public void refreshOrder() {
        orderArea.setText("");
        for (Product product : order.getProducts()) {
            orderArea.append(
            product.getName() + "\n" +
                    String.format("$%.2f%n%n",product.getPrice())
            );

        }
        totalLabel.setText(
                String.format("Subtotal: $%.2f",
                        order.getTotalPrice())
        );
    }

}
