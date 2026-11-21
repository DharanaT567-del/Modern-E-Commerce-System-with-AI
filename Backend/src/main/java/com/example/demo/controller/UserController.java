
package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.jwtservice;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final jwtservice jwtService;

    public UserController(jwtservice jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return user;
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        boolean isAuthenticated = true;

        if (isAuthenticated) {
            return jwtService.generateToken(user.getUsername());
        } else {
            return "Login Failed";
        }
    }
}
