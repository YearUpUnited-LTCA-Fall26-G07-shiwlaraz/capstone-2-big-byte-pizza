package com.bigbytepizza.model.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SideTest {
    @Test /// Red pepper side is 0.00
    void redPepperPrice() {
        assertEquals(0.00, Side.RED_PEPPER.getPrice(), 0.001);
    }
    @Test /// Parmesan side price is 0.00
    void parmesanPrice() {
        assertEquals(0.00, Side.PARMESAN.getPrice(), 0.001);
    }

}