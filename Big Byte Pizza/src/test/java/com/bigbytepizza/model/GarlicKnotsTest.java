package com.bigbytepizza.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//3.99, 5.99, 6.99, 9.99
class GarlicKnotsTest {
    @Test /// 1 knot price 1.50
    void oneKnotsPrice() {
        GarlicKnots knots = new GarlicKnots("GarlicKnots", 1);
        assertEquals(1.50, knots.getPrice(), 0.001);
    }

    @Test /// Three knot price 4.50
    void threeKnotsPrice() {
        GarlicKnots knots = new GarlicKnots("GarlicKnots",  3);
        assertEquals(4.50, knots.getPrice(), 0.001);
    }

    @Test /// Five knots price 7.50
    void fiveKnotsPrice() {
        GarlicKnots knots = new GarlicKnots("GarlicKnots",  5);
        assertEquals(7.50, knots.getPrice(), 0.001);
    }

    @Test /// Ten knots price 15.00
    void tenKnotsPrice() {
        GarlicKnots knots = new GarlicKnots("Garlic Knots", 10);
        assertEquals(15.00, knots.getPrice(), 0.001);
    }
    @Test /// Zero knots price 0 $
    void zeroKnotsPrice() {
        GarlicKnots knots = new GarlicKnots("Garlic Knots", 0);
        assertEquals(0.00, knots.getPrice(), 0.001);
    }
    @Test /// Updated knots price should update the quantity
    void updatedQuantityPrice() {
        GarlicKnots knots = new GarlicKnots("Garlic Knots", 2);
        knots.setQuantity(5);
        assertEquals(7.50, knots.getPrice(), 0.001);
    }

}