package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void greetReturnsMessage() {
        assertEquals("Hello, Duck!", App.greet("Duck"));
    }

    @Test
    void addAddsNumbers() {
        assertEquals(8, App.add(2, 6));
    }
}