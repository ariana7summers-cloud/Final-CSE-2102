package com.example.demo;

import org.junit.jupiter.api.Test;
import com.example.demo.model.Count;
import static org.junit.jupiter.api.Assertions.*;

class CountTests {

    @Test
    void testGetCount() {
        Count count = new Count();
        assertEquals(0, count.getCount());
        
        count.count = 5; // Directly update public field
        assertEquals(5, count.getCount());
    }
}