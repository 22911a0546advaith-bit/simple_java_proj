package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void greetReturnsMessage() {
        assertEquals("Hello, Dev!", App.greet("Dev"));
    }

    @Test
    void addAddsNumbers() {
        assertEquals(5, App.add(2, 3));
    }
}