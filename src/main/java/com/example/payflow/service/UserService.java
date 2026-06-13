package com.example.payflow.service;

import com.example.payflow.entity.User;
import com.example.payflow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    /*
     Spring creates an object (bean) of UserRepository automatically
     and injects it here during application startup.
     This is called Dependency Injection.
    */

    public User registerUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User findByUpiId(String upiId) {
        return userRepository.findByUpiId(upiId);
    }
    public List<User> getUsersWithBalanceAbove(double amount) {
        return userRepository.findUsersWithBalanceGreaterThan(amount);
    }
}