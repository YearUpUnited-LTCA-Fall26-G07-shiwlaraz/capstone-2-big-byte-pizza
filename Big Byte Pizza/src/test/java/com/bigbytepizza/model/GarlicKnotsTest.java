package com.bigbytepizza.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//3.99, 5.99, 6.99, 9.99
class GarlicKnotsTest {
    @Test
    void smallKnotsPrice() {
        GarlicKnots knots = new GarlicKnots("GarlicKnots", "small", 3);
        assertEquals(11.97, knots.getPrice(), 0.001);
    }

    @Test
    void mediumKnotsPrice() {
        GarlicKnots knots = new GarlicKnots("GarlicKnots", "medium", 1);
        assertEquals(5.99, knots.getPrice(), 0.001);
    }

    @Test
    void largeKnotsPrice() {
        GarlicKnots knots = new GarlicKnots("GarlicKnots", "large", 1);
        assertEquals(6.99, knots.getPrice(), 0.001);
    }

    @Test
    void extraLargeKnotsPrice() {
        GarlicKnots knots = new GarlicKnots("GarlicKnots", "extra large", 1);
        assertEquals(9.99, knots.getPrice(), 0.001);
    }
    @Test ///Price Without quantity should return 0.00
    void PriceWithOutQuantity() {
        GarlicKnots knots = new GarlicKnots("GarlicKnots", "extra large", 0);
        assertEquals(0.00, knots.getPrice(), 0.001);
    }


}