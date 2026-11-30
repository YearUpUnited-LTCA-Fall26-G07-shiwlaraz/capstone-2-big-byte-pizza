package com.bigbytepizza.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PizzaTest {
    //Small: 7.99, Medium : 10.99, Large: 13.99, Extra Large: 16.99
    //StuffedCrust: $ 2.99.
    @Test
    void smallPizzaPrice() {
        Pizza piz = new Pizza (" ", 8, "", false);
        assertEquals(7.99 , piz.getPrice(), 0.001);
    }

    @Test
    void mediumPizzaPrice() {
        Pizza piz = new Pizza (" ", 10, "", false);
        assertEquals(10.99 , piz.getPrice(), 0.001);
    }

    @Test
    void largePizzaPrice() {
        Pizza piz = new Pizza (" ", 12, "", false);
        assertEquals(13.99 , piz.getPrice(), 0.001);
    }
    @Test
    void extraLargePizzaPrice() {
        Pizza piz = new Pizza (" ", 14, "", false);
        assertEquals(16.99 , piz.getPrice(), 0.001);
    }
    //--------------------------------------------------------------//
    @Test
    // Small Pizza With one Sauce Should not increase the price
    void smallPizzaWithOneSauce() {
        Pizza piz = new Pizza (" ", 8, "", false);
        piz.addSauce("Tomato sauce") ;
        assertEquals(7.99 , piz.getPrice(), 0.001);

    }
    @Test
    void smallPizzaWithTwoSauce() {
        // Small pizza with two sauce should increase price of small pizza by .50 cent
        Pizza piz = new Pizza (" ", 8, "", false);
        piz.addSauce("Tomato sauce") ;
        piz.addSauce("BBQ Sauce");

        assertEquals(7.99 + .50 , piz.getPrice(), 0.001);
    }
    @Test
    void smallPizzaWithThreeSauce() {
        // Small pizza with two sauce should increase price of small pizza by $1.
        Pizza piz = new Pizza (" ", 8, "", false);
        piz.addSauce("Tomato sauce") ;
        piz.addSauce("BBQ Sauce");
        piz.addSauce("BBQ Sauce");

        assertEquals(7.99 + .50 + .50 , piz.getPrice(), 0.001);

    }
    //-----------------------------------------------------------------------//
    /// Pizza Price Test With Stuffed Crust.
    @Test // adding stuff crust will increase the price by $2.99
    void smallPizzaPriceWithStuffedCrust() {
        Pizza piz = new Pizza (" ", 8, "", true);
        assertEquals(7.99 + 2.99 , piz.getPrice(), 0.001);
    }
    @Test //Large pizza with StuffedCrust 19.98
    void extraLargePizzaPriceWithStuffedCrust() {
        Pizza piz = new Pizza (" ", 14, "", true);
        assertEquals(16.99 + 2.99 , piz.getPrice(), 0.001);
    }


    //-------------------------------------------------------------------------------//
    /// Pizza price with Sides Test
    @Test // Pizza With Garlic Bread Should Increase the price by 3.99
    void PizzaWithOneSide () {
        Pizza piz = new Pizza (" ", 8, "", false);
        piz.addSide("Garlic Bread");
        assertEquals(7.99 + 3.99 , piz.getPrice(), 0.001);
    }
    @Test // Pizza With Onion Rings and Meatball Should increase the price by 4.99 and
    void PizzaWithTwoSides() {
        Pizza piz = new Pizza (" ", 8, "", false);
        piz.addSide("Onion Rings");
        piz.addSide("Meatballs");
        assertEquals(7.99 + 4.99 + 6.99, piz.getPrice(), 0.001);

    }
    @Test /* Pizza With Cheese Fries,BB@ Wings and Garden Salads Should increase the price by
      5.99 + 8.99 + 4.99 */

    void PizzaWithThreeSides() {
        Pizza piz = new Pizza (" ", 8, "", false);
        piz.addSide("Cheese Fries");
        piz.addSide("BBQ Wings");
        piz.addSide("Garden Salad");

        assertEquals(7.99 + 5.99 + 8.99 + 4.99, piz.getPrice(), 0.001);
    }
    /// Customized price test;
    @Test // Customized price test of large pizza = 32.46
    void fullyCustomizedPizzaPrice() {
        Pizza piz = new Pizza("Custom Pizza", 14, "Thin", true);

        piz.addSauce("Tomato Sauce");
        piz.addSauce("BBQ Sauce");

        piz.addSide("Onion Rings");
        piz.addSide("Meatballs");

        assertEquals(16.99 + 2.99 + .50 + 4.99 + 6.99 , piz.getPrice(), 0.001);
    }

    @Test
    void pizzaWithOneTopping() {
        Pizza piz = new Pizza (" ", 14, "", false);
        Topping top = new Topping("Pepperoni", " ","");
        piz.addTopping(top);
        assertEquals(16.99 + 1.50 , piz.getPrice(), 0.001);
    }

}