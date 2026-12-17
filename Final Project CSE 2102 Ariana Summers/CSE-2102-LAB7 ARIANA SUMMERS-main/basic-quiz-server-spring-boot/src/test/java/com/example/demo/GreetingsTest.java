package com.example.demo;

import org.junit.jupiter.api.Test;
import com.example.demo.model.Greeting;
import static org.junit.jupiter.api.Assertions.*;

class GreetingsTest {

    @Test
    void testGettersAndSetters() {
        Greeting greeting = new Greeting();
        greeting.setId(1L);
        greeting.setContent("Hello, Thymeleaf!");

        assertEquals(1L, greeting.getId());
        assertEquals("Hello, Thymeleaf!", greeting.getContent());
    }
}


