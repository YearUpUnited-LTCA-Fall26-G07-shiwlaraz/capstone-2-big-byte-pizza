package com.bigbytepizza.service;

import com.bigbytepizza.model.Pizza;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {
    @Test
    void testingAddOrder() {
        Order order = new Order();
        Pizza piz = new Pizza("Pepperoni", 8, "Thin", false);
        order.addProduct(piz);
        assertEquals(7.99, order.getTotalPrice(), 0.001);
    }

    @Test
    void removeOrderTest() {
        Order order = new Order();
        Pizza piz = new Pizza("Pepperoni", 8, "Thin", false);
        order.addProduct(piz);
        assertEquals(7.99, order.getTotalPrice(), 0.001);
        order.removeProduct(piz);
        assertEquals(0.00, order.getTotalPrice(), 0.001);
    }

}