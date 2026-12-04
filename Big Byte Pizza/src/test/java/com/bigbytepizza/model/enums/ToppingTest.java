package com.bigbytepizza.model.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ToppingTest {

    @Test
    void smallPizzaMeatPrice() {
        assertEquals(1.00, Topping.PEPPERONI.getPrice(PizzaSize.SMALL));
    }
    @Test
    void mediumPizzaMeatPrice() {
        assertEquals(2.00, Topping.CHICKEN.getPrice(PizzaSize.MEDIUM));
    }
    @Test
    void largePizzaMeatPrice() {
        assertEquals(3.00, Topping.BACON.getPrice(PizzaSize.LARGE));
    }
    @Test
    void smallPizzaCheesePrice() {
        assertEquals(0.75, Topping.MOZZARELLA.getPrice(PizzaSize.SMALL));
    }
    @Test
    void mediumPizzaCheesePrice() {
        assertEquals(1.50, Topping.MOZZARELLA.getPrice(PizzaSize.MEDIUM));
    }
    @Test
    void largePizzaCheesePrice() {
        assertEquals(2.25, Topping.GOAT_CHEESE.getPrice(PizzaSize.LARGE));
    }
    @Test
    void smallPizzaRegularToppingPrice() {
        assertEquals(0.00, Topping.ONIONS.getPrice(PizzaSize.SMALL));
    }

    @Test
    void regularLargePizzaToppingPrice() {
        assertEquals(0.00, Topping.MUSHROOMS.getPrice(PizzaSize.LARGE), 0.001);
    }
    @Test
    void mediumExtraMeatPrice() {
        assertEquals(1.00, Topping.PEPPERONI.getExtraPrice(PizzaSize.MEDIUM), 0.001);
    }

    @Test
    void largeExtraCheesePrice() {
        assertEquals(0.90, Topping.MOZZARELLA.getExtraPrice(PizzaSize.LARGE), 0.001);
    }


}