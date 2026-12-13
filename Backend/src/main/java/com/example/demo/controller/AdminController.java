package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/dashboard")
    public String dashboard() {

        return "Welcome to Admin Dashboard";
    }

    @GetMapping("/reports")
    public String reports() {

        return "Admin reports loaded successfully";
    }
}