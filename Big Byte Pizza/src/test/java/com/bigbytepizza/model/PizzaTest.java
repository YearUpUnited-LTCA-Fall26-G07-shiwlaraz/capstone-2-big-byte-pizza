package com.bigbytepizza.model;

import com.bigbytepizza.model.enums.PizzaSize;
import com.bigbytepizza.model.enums.Crust;
import com.bigbytepizza.model.enums.Side;
import com.bigbytepizza.model.enums.Topping;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PizzaTest {

    @Test
    void getPriceMethodTest() {
        Pizza piz = new Pizza("Custom Pizza",
                PizzaSize.LARGE, Crust.THIN, false);

        assertEquals(16.50, piz.getPrice(), 0.001);
    }

    @Test
    void getPriceMethodWithSides() {
        Pizza piz = new Pizza("Custom Pizza",
                PizzaSize.LARGE, Crust.THIN, false);

        piz.addSide(Side.RED_PEPPER);
        piz.addSide(Side.PARMESAN);

        assertEquals(16.50, piz.getPrice(), 0.001);
    }

    @Test
    void getPriceMethodWithToppings() {
        Pizza piz = new Pizza("Sausage Pizza",
                PizzaSize.LARGE, Crust.THIN, false);

        piz.addTopping(Topping.SAUSAGE);

        assertEquals(19.50, piz.getPrice(), 0.001);
    }

    @Test
    void getPriceMethodWithExtraToppings() {
        Pizza piz = new Pizza("Sausage Pizza", PizzaSize.LARGE, Crust.THIN, false);
        piz.addTopping(Topping.SAUSAGE);
        piz.addExtraTopping(Topping.SAUSAGE);
        assertEquals(21.00, piz.getPrice(), 0.001);
    }
    @Test
    void getPriceMethodWithStuffedCrust() {
        Pizza piz = new Pizza("Custom Pizza", PizzaSize.LARGE, Crust.THIN, true);
        assertEquals(19.49, piz.getPrice(), 0.001);
    }
}