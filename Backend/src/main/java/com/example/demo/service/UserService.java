package com.example.demo.service;
import com.example.demo.dao.UserRepo;
import com.example.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepo repo;
    public User saveUser(User user){
        return repo.save(user);
    }
}


