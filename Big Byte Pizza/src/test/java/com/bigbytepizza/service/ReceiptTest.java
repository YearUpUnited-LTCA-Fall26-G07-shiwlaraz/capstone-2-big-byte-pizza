package com.bigbytepizza.service;

import com.bigbytepizza.model.Pizza;
import com.bigbytepizza.model.enums.PizzaSize;
import com.bigbytepizza.model.enums.Crust;
import com.bigbytepizza.model.enums.Topping;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptTest {

    @Test
    void generateReceipt() {
        Order ord = new Order();

        Pizza piz = new Pizza("Pepperoni",
                PizzaSize.LARGE, Crust.THIN, false);

        piz.addTopping(Topping.PEPPERONI);
        ord.addProduct(piz);

        Receipt receipt = new Receipt();
        String orderDetails = receipt.generateReceipt(ord);

        System.out.println(orderDetails);

        assertNotNull(orderDetails);
        assertTrue(orderDetails.contains("BIG BYTE PIZZA"));
        assertTrue(orderDetails.contains("Pepperoni Pizza"));
        assertTrue(orderDetails.contains("16 inches"));
        assertTrue(orderDetails.contains("Thin"));
        assertTrue(orderDetails.contains("$19.50"));
        assertTrue(orderDetails.contains("$20.67"));
        assertTrue(orderDetails.contains("TOTAL"));
        assertTrue(orderDetails.contains("THANK YOU FOR YOUR ORDER!"));
    }
    @Test
    void receiptFileCreationTest() {
        Order order = new Order();
        Pizza pizza = new Pizza("Custom Pizza",
                PizzaSize.LARGE, Crust.THIN, false);
        order.addProduct(pizza);
        Receipt receipt = new Receipt();
        String filename = order.getLocalDateTime()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"))
                + ".txt";
        File file = new File("receipts/" + filename);
        assertFalse(file.exists());
        try {receipt.writeReceipt(order);
            assertTrue(file.exists());
            assertTrue(file.length() > 0);
        } finally {
            file.delete();
        }
    }
}