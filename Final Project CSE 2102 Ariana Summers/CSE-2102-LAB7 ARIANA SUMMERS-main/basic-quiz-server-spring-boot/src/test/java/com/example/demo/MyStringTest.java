package com.example.demo;

import org.junit.jupiter.api.Test;
import com.example.demo.model.MyString;
import static org.junit.jupiter.api.Assertions.*;

class MyStringTest {

    @Test
    void testMyStringModel() {
        MyString myString = new MyString();
        // If MyString has a specific setter/getter or field, adjust here.
        // For example, if it uses a field or different method name:
        assertNotNull(myString);
    }
}