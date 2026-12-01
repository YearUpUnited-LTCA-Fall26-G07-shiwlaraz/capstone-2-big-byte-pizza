package com.bigbytepizza.model;
import com.bigbytepizza.model.PizzaV2.PizzaSize;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PizzaV2Test {
    @Test
    void getPriceMethodTest() {
        PizzaV2 piz = new PizzaV2("Pepperoni", PizzaSize.EXTRA_LARGE, "Thin", false);
        assertEquals(16.99 , piz.getPrice(), 0.001);

    }
    @Test
    void getPriceMethodWithSides() {
        PizzaV2 piz = new PizzaV2("Pepperoni", PizzaSize.EXTRA_LARGE, "Thin", false);
        piz.addSide(PizzaV2.Side.MEATBALLS);
        piz.addSide(PizzaV2.Side.GARLIC_BREAD);
        assertEquals(27.97, piz.getPrice(), 0.001);

    }
    @Test
    void getPriceMethodWithDrink() {
        PizzaV2 piz = new PizzaV2("Pepperoni", PizzaSize.EXTRA_LARGE, "Thin", false);
        piz.addTopping(PizzaV2.Topping.SAUSAGE);
        assertEquals(16.99 + 1.50 , piz.getPrice(), 0.001);

    }

}