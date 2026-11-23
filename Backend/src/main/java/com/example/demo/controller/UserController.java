package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.JwtService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UserController {


    private final JwtService jwtService;


    public UserController(JwtService jwtService) {
        this.jwtService = jwtService;
    }



    @PostMapping("/register")
    public User register(@RequestBody User user) {

        return user;

    }



    @PostMapping("/login")
    public String login(@RequestBody User user) {


        // Temporary authentication logic
        boolean isAuthenticated = true;


        if(isAuthenticated) {

            return jwtService.generateToken(
                    user.getUsername()
            );

        } else {

            return "Login Failed";

        }

    }

}