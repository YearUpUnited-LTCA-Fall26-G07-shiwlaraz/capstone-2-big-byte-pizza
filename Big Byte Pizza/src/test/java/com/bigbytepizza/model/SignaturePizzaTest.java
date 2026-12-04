package com.bigbytepizza.model;
import com.bigbytepizza.model.enums.Topping;
import com.bigbytepizza.model.enums.Sauce;
import com.bigbytepizza.model.enums.Crust;
import com.bigbytepizza.model.enums.PizzaSize;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SignaturePizzaTest {
    @Test /// margherita pizza getPrice should be 13.50
    void margheritaSignaturePizzaTest() {
        SignaturePizza piz = SignaturePizza.margherita();
        assertEquals(13.50, piz.getPrice(), 0.001);
    }
    @Test /// vaggie pizza getPrice should be 9.25
    void vaggieSignaturePizzaTest() {
        SignaturePizza vegPizza = SignaturePizza.veggie();
        assertEquals(9.25, vegPizza.getPrice());

    }
    @Test /// Margherita Pizzas size should return MEDIUM, crust regular,

    void margheritaSizeAndCrust() {
        SignaturePizza margPizza = SignaturePizza.margherita();
        assertEquals(PizzaSize.MEDIUM, margPizza.getSize());
        assertEquals(Crust.REGULAR, margPizza.getCrust());
        assertFalse(margPizza.isStuffedCrust());
    }
    @Test /// Veggie Pizzas size should return SMALL, crust REGULAR,
    void veggieSizeAndCrust() {
        SignaturePizza pizza = SignaturePizza.veggie();

        assertEquals(PizzaSize.SMALL, pizza.getSize());
        assertEquals(Crust.REGULAR, pizza.getCrust());
        assertFalse(pizza.isStuffedCrust());
    }
    @Test /// Margherita Pizza has three topping, It should return 3 when get size called.
    void margheritaToppingsTest() {
        SignaturePizza piz = SignaturePizza.margherita();

        assertEquals(3, piz.getToppings().size());
        assertTrue(piz.getToppings().contains(Topping.MOZZARELLA));
        assertTrue(piz.getToppings().contains(Topping.TOMATOES));
        assertTrue(piz.getToppings().contains(Topping.BASIL));


    }
    @Test /// Veggie Pizza has three topping, It should return 5 when get size called.
    void veggieToppings() {
        SignaturePizza pizza = SignaturePizza.veggie();

        assertEquals(5, pizza.getToppings().size());
        assertTrue(pizza.getToppings().contains(Topping.BELL_PEPPERS));
        assertTrue(pizza.getToppings().contains(Topping.SPINACH));
        assertTrue(pizza.getToppings().contains(Topping.OLIVES));
        assertTrue(pizza.getToppings().contains(Topping.ONIONS));
        assertTrue(pizza.getToppings().contains(Topping.MOZZARELLA));
    }
    @Test /// Margherita Pizza has 2 sauce, It should return 2 when get size called.
    void margheritaSauces() {
        SignaturePizza pizza = SignaturePizza.margherita();

        assertEquals(2, pizza.getSauces().size());
        assertTrue(pizza.getSauces().contains(Sauce.MARINARA));
        assertTrue(pizza.getSauces().contains(Sauce.OLIVE_OIL));
    }
    @Test /// Vaggie Pizza has 1 sauce, It should return 1 when get size called.
    void veggieSauces() {
        SignaturePizza pizza = SignaturePizza.veggie();

        assertEquals(1, pizza.getSauces().size());

        assertTrue(pizza.getSauces().contains(Sauce.MARINARA));
    }
}

