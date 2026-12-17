package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {

    @GetMapping(path = "/")
    @ResponseStatus(HttpStatus.OK)
    public String getRoot() {
        return "Good day!";
    }

    @PostMapping(path = "/say-hi-back", consumes = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    public String sayHiBack(@RequestParam(value = "data", defaultValue = "Enjoy your day!\n") String data) {
        return "Echo: " + data;
    }

    @PostMapping(path = "/email-address-valid", consumes = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    public String isEmailValid(@RequestParam(value = "email") String email) {
        String data = "";
        if (email != null && email.contains("@") && email.contains(".")) {
            data = "Valid email address.";
        } else {
            data = "Invalid email address.";
        }
        return "Email check: " + email + " is " + data + "\n";
    }

    @PostMapping(path = "/password-quality", consumes = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    public String getPasswordQuality(@RequestParam(value = "password") String password) {
        if (password == null || password.isEmpty()) {
            return "Password quality: Weak\n";
        }
        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasLower = password.matches(".*[a-z].*");
        boolean hasDigit = password.matches(".*[0-9].*");
        
        String quality = (password.length() >= 8 && hasUpper && hasLower && hasDigit) ? "Strong" : "Weak";
        return "Password quality: " + quality + "\n";
    }
}