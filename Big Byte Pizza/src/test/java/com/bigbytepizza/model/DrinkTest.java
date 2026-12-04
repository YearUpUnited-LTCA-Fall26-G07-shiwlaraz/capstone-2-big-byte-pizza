package com.bigbytepizza.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DrinkTest {

    @Test /// Small Drink Quantity one price 2.00
    void smallDrinkPrice() {
        Drink drink = new Drink("Coca-Cola", "Small", 1);
        assertEquals(2.00, drink.getPrice(), 0.001);
    }
    @Test /// Medium Drink Quantity one price 2.50
    void mediumDrinkPrice() {
        Drink drink = new Drink("Pepsi", "Medium", 1);
        assertEquals(2.50, drink.getPrice(), 0.001);
    }
    @Test /// Large Drink Quantity one price 3.00
    void largeDrinkPrice() {
        Drink drink = new Drink("Sprite", "Large", 1);
        assertEquals(3.00, drink.getPrice(), 0.001);
    }
    @Test /// Medium 5 drinks 12.40 $
    void multipleDrinksPrice() {
        Drink drink = new Drink("Diet Coke", "Medium", 5);
        assertEquals(12.50, drink.getPrice(), 0.001);
    }
    @Test /// 0 quantity 0 $
    void zeroQuantityPrice() {
        Drink drink = new Drink("Pepsi", "Small", 0);

        assertEquals(0.00, drink.getPrice(), 0.001);
    }
    @Test ///  Quantity change increase the quantity.
    void updatedQuantityPrice() {
        Drink drink = new Drink("Sprite", "Large", 2);
        drink.setQuantity(5);
        assertEquals(15.00, drink.getPrice(), 0.001);
    }

    @Test ///  Size updated updates the size;.
    void updatedSizePrice() {
        Drink drink = new Drink("Coca-Cola", "Small", 2);
        drink.setSize("Large");
        assertEquals(6.00, drink.getPrice(), 0.001);
    }

    @Test /// Case-insensitive size allows user to add drink
    void caseInsensitiveSize() {
        Drink drink = new Drink("Pepsi", "LARGE", 2);
        assertEquals(6.00, drink.getPrice(), 0.001);
    }
}