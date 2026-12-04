package com.bigbytepizza.service;

import com.bigbytepizza.model.Pizza;
import com.bigbytepizza.model.enums.PizzaSize;
import com.bigbytepizza.model.enums.Crust;
import com.bigbytepizza.model.enums.Topping;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptTest {

    @Test
    void generateReceipt() {
        Order ord = new Order();
        Pizza piz = new Pizza("Pepperoni", PizzaSize.LARGE, Crust.THIN, false);
        piz.addTopping(Topping.PEPPERONI);
        ord.addProduct(piz);
        Receipt receipt = new Receipt();
        String orderDetails = receipt.generateReceipt(ord);
        assertNotNull(orderDetails);
        assertTrue(orderDetails.contains("BIG BYTE PIZZA"));
        assertTrue(orderDetails.contains("Pepperoni"));
        assertTrue(orderDetails.contains("16 inches"));
        assertTrue(orderDetails.contains("THIN"));
        assertTrue(orderDetails.contains("$19.50"));
        assertTrue(orderDetails.contains("$20.67"));
        assertTrue(orderDetails.contains("TOTAL"));
        assertTrue(orderDetails.contains("THANK YOU FOR YOUR ORDER!"));

        System.out.println(orderDetails);
    }
}