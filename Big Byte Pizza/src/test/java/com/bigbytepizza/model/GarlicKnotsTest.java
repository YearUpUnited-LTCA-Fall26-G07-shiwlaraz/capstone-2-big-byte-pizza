package com.bigbytepizza.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//3.99, 5.99, 6.99, 9.99
class GarlicKnotsTest {
    @Test
    void smallKnotsPrice() {
        GarlicKnots knots = new GarlicKnots("", "small");
        assertEquals(3.99, knots.getPrice(), 0.001);
    }

    @Test
    void mediumKnotsPrice() {
        GarlicKnots knots = new GarlicKnots("", "medium");
        assertEquals( 5.99, knots.getPrice(),0.001);
    }

    @Test
    void largeKnotsPrice () {
        GarlicKnots knots = new GarlicKnots("", "large");
        assertEquals(6.99, knots.getPrice(), 0.001);
    }
    @Test
    void extraLargeKnotsPrice() {
        GarlicKnots knots = new GarlicKnots("", "extra large");
        assertEquals(9.99, knots.getPrice(), 0.001);
    }


}