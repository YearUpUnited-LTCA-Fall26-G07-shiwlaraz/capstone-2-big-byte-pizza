package com.bigbytepizza.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.*;

class DrinkTest {
    @Test
    void smallDrinkPrice () {
        Drink drink = new Drink("Coca-Cola","small", 1);
        assertEquals(1.50, drink.getPrice(), 0.001);

    }
    @Test
    void mediumDrinkPrice() {
        Drink drink = new Drink("Diet Coke" ,"medium", 1);
        assertEquals(2.00, drink.getPrice(), 0.001 );
    }

    @Test
    void largeTwoDrinkPrice() {
        Drink drink = new Drink("Pepsi", "large", 2);
        assertEquals(5.00, drink.getPrice(), 0.001);
    }

    @Test
    void extraLargeDrinkPrice() {
        Drink drink = new Drink("Sprite","extra large", 1);
        assertEquals(3.00, drink.getPrice(),0.001);
    }
    @Test /// Price without quantity should return 0
    void priceWithOutQuantity() {
        Drink drink = new Drink("Sprite","extra large", 0);
        assertEquals(0.00, drink.getPrice(),0.001);
    }

}