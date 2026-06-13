package com.example.payflow.controller;

import com.example.payflow.entity.User;
import com.example.payflow.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Register User (POST)
    @PostMapping
    public User registerUser(@RequestBody User user) {
        return userService.registerUser(user);
    }

    // Get All Users (GET)
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Get User by ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // Get User by UPI ID
    @GetMapping("/upi/{upiId}")
    public User getUserByUpi(@PathVariable String upiId) {
        return userService.findByUpiId(upiId);
    }
    @GetMapping("/rich/{amount}")
    public List<User> getUsersWithBalance(@PathVariable double amount) {
        return userService.getUsersWithBalanceAbove(amount);
    }
}