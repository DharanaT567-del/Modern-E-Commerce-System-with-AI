package com.example.demo.service;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public User saveUser(User user) {
        if (userRepository.existsByUsername(
                user.getUsername())) {
            throw new IllegalArgumentException(
                    "Username already exists"
            );
        }
        User newUser = new User();
        newUser.setUsername(user.getUsername());
        newUser.setPassword(
                passwordEncoder.encode(user.getPassword())
        );
        newUser.setRole(Role.USER);
        return userRepository.save(newUser);
    }
}
