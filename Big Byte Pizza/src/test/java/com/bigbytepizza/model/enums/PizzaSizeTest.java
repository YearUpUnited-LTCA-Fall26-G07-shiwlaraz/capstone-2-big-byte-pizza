package com.bigbytepizza.model.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PizzaSizeTest {
    @Test
    void smallPizza() {
        assertEquals(8, PizzaSize.SMALL.getSize(), 0.001);
    }
    @Test
    void mediumPizza() {
        assertEquals(12, PizzaSize.MEDIUM.getSize(), 0.001);
    }
    @Test
    void LargePizza() {
        assertEquals(16, PizzaSize.LARGE.getSize(), 0.001);
    }

    @Test
    void smallPizzaPrice() {
        assertEquals(8.50, PizzaSize.SMALL.getPrice(), 0.001);
    }
    @Test
    void mediumPizzaPrice() {
        assertEquals(12.00, PizzaSize.MEDIUM.getSize(), 0.001);
    }
    @Test
    void largePizzaPrice() {
        assertEquals(16.00, PizzaSize.LARGE.getSize(), 0.001);
    }







}