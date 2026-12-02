package com.practice;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {
    @Test
    void returnsGreetingForName() {
        assertEquals("Hello, Alfaiz! Your Java CI/CD project is running.",
                App.greeting("Alfaiz"));
    }

    @Test
    void trimsWhitespace() {
        assertEquals("Hello, Jenkins! Your Java CI/CD project is running.",
                App.greeting("  Jenkins  "));
    }

    @Test
    void usesDefaultForBlankName() {
        assertEquals("Hello, DevOps Learner! Your Java CI/CD project is running.",
                App.greeting("   "));
    }
}
