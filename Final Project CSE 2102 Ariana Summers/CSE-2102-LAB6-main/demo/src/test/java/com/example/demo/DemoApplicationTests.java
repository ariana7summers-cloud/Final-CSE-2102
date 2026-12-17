package com.example.demo;

import com.example.demo.controller.MainController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MainController.class)
public class DemoApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testGetRoot() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string("Good day!"));
    }

    @Test
    public void testEmailValid() throws Exception {
        mockMvc.perform(post("/email-address-valid")
                .contentType(MediaType.APPLICATION_JSON)
                .param("email", "test@uconn.edu"))
                .andExpect(status().isCreated())
                .andExpect(content().string("Email check: test@uconn.edu is Valid email address.\n"));
    }

    @Test
    public void testPasswordQuality() throws Exception {
        mockMvc.perform(post("/password-quality")
                .contentType(MediaType.APPLICATION_JSON)
                .param("password", "Secure123!"))
                .andExpect(status().isCreated())
                .andExpect(content().string("Password quality: Strong\n"));
    }
}