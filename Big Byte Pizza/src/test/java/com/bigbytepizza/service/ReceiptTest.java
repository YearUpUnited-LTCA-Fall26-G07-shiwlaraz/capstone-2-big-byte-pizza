package com.bigbytepizza.service;

import com.bigbytepizza.model.Pizza;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptTest {
    @Test /// Generate receipt Should return the order details containing info.
    void generateReceipt() {
        Order ord = new Order();
        Pizza piz = new Pizza("Pepperoni", 14, "thin", false);
        ord.addProduct(piz);
        Receipt receipt = new Receipt();
        String orderDetails = receipt.generateReceipt(ord);

        assertNotNull(orderDetails);
        assertTrue(orderDetails.contains("BIG BYTE PIZZA"));
        assertTrue(orderDetails.contains("Pepperoni"));
        assertTrue(orderDetails.contains("14 inches"));
        assertTrue(orderDetails.contains("thin"));
        assertTrue(orderDetails.contains("$16.99"));
        assertTrue(orderDetails.contains("TOTAL"));
        assertTrue(orderDetails.contains("THANK YOU FOR YOUR ORDER!"));

        System.out.println(orderDetails);

    }

}