package com.bigbytepizza.model;
import com.bigbytepizza.model.Pizza.PizzaSize;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PizzaV2Test {
    @Test
    void getPriceMethodTest() {
        Pizza piz = new Pizza("Pepperoni", PizzaSize.LARGE, "Thin", false);
        assertEquals(16.99 , piz.getPrice(), 0.001);

    }
    @Test
    void getPriceMethodWithSides() {
        Pizza piz = new Pizza("Pepperoni", PizzaSize.LARGE, "Thin", false);
        piz.addSide(Pizza.Side.MEATBALLS);
        piz.addSide(Pizza.Side.GARLIC_BREAD);
        assertEquals(27.97, piz.getPrice(), 0.001);

    }
    @Test
    void getPriceMethodWithDrink() {
        Pizza piz = new Pizza("Pepperoni", PizzaSize.LARGE, "Thin", false);
        piz.addTopping(Pizza.Topping.SAUSAGE);
        assertEquals(16.99 + 1.50 , piz.getPrice(), 0.001);

    }

}