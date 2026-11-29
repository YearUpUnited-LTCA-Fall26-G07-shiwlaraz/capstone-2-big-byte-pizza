package com.bigbytepizza.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.*;

class DrinkTest {
    @Test
    void smallDrinkPrice () {
        Drink drink = new Drink("Coca-Cola","small", "");
        assertEquals(1.50, drink.getPrice(), 0.001);

    }
    @Test
    void mediumDrinkPrice() {
        Drink drink = new Drink("Diet Coke" ,"medium", "");
        assertEquals(2.00, drink.getPrice(), 0.001 );
    }

    @Test
    void largeDrinkPrice() {
        Drink drink = new Drink("Pepsi", "large", "");
        assertEquals(2.50, drink.getPrice(), 0.001);
    }

    @Test
    void extraLargeDrinkPrice() {
        Drink drink = new Drink("Sprite","extra large", "");
        assertEquals(3.00, drink.getPrice(),0.001);
    }

}