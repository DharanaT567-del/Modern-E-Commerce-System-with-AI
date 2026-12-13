package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, unique = true)
    private String username;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.USER;

    // Default constructor
    public User() {
    }

    // Parameterized constructor
    public User(String username, String password, Role role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // ID getter
    public int getId() {
        return id;
    }

    // ID setter
    public void setId(int id) {
        this.id = id;
    }

    // Username getter
    public String getUsername() {
        return username;
    }

    // Username setter
    public void setUsername(String username) {
        this.username = username;
    }

    // Password getter
    public String getPassword() {
        return password;
    }

    // Password setter
    public void setPassword(String password) {
        this.password = password;
    }

    // Role getter
    public Role getRole() {
        return role;
    }

    // Role setter
    public void setRole(Role role) {
        this.role = role;
    }
}