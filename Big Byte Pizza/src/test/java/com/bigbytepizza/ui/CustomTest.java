package com.bigbytepizza.ui;

import com.bigbytepizza.service.Order;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

class CustomTest {

    @Test
    void invalidCrustSelectionTest() {
        InputStream originalInput = System.in;
        try {
            System.setIn(new ByteArrayInputStream("1\n8\n0\n".getBytes()));
            Order order = new Order();
            Custom custom = new Custom(order);
            assertDoesNotThrow(() -> custom.addPizza());
            assertTrue(order.getProducts().isEmpty());
        } finally {
            System.setIn(originalInput);
        }
    }
}