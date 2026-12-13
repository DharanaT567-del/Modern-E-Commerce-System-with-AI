package com.example.demo.controller;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @GetMapping("/profile")
    public Map<String, Object> getProfile(Authentication authentication) {
        return Map.of(
                "username",
                authentication.getName(),
                "roles",
                authentication.getAuthorities()
        );
    }
    @GetMapping("/home")
    public String home() {
        return "Welcome to User Dashboard";
    }
}