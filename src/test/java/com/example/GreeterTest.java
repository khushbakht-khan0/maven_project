package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GreeterTest {

    private final Greeter greeter = new Greeter();

    @Test
    void greet_withName_returnsGreeting() {
        assertEquals("Hello, World!", greeter.greet("World"));
    }

    @Test
    void greet_withNull_returnsFallback() {
        assertEquals("Hello, stranger!", greeter.greet(null));
    }

    @Test
    void greet_withBlank_returnsFallback() {
        assertEquals("Hello, stranger!", greeter.greet("   "));
    }
}
