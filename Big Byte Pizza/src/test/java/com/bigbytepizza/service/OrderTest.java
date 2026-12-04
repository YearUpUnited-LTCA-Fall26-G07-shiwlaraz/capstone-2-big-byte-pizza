package com.bigbytepizza.service;

import com.bigbytepizza.model.Pizza;
import com.bigbytepizza.model.enums.PizzaSize;
import com.bigbytepizza.model.enums.Crust;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void testingAddOrder() {
        Order order = new Order();
        Pizza piz = new Pizza("Pepperoni", PizzaSize.SMALL, Crust.THIN, false);
        order.addProduct(piz);
        assertEquals(8.50, order.getTotalPrice(), 0.001);
    }

    @Test
    void removeOrderTest() {
        Order order = new Order();
        Pizza piz = new Pizza("Pepperoni", PizzaSize.SMALL, Crust.THIN, false);
        order.addProduct(piz);
        assertEquals(8.50, order.getTotalPrice(), 0.001);
        order.removeProduct(piz);
        assertEquals(0.00, order.getTotalPrice(), 0.001);
    }
}