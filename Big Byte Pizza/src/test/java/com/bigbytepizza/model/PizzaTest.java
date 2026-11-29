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

    @Test // adding stuff crust will increase the price by $2.99
    void smallPizzaPriceWithStuffedCrust() {
        Pizza piz = new Pizza (" ", 8, "", true);
        assertEquals(7.99 + 2.99 , piz.getPrice(), 0.001);
    }

}