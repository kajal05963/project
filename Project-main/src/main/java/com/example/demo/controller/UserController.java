package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    public UserService uservice;

    
    @PostMapping("/add")
    public User addUser(@RequestBody User u) {

        return uservice.addUser(u);
    }

    
    @GetMapping("/all")
    public List<User> getAllUsers() {

        return uservice.getAllUsers();
    }

    
    @GetMapping("/{id}")
    public User getUserById(@PathVariable long id) {

        return uservice.getUserById(id);
    }

    @PutMapping("/update/{id}")
    public User updateUser(@PathVariable long id,
                           @RequestBody User u) {

        return uservice.updateUser(id, u);
    }

    
    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable long id) {

        uservice.deleteUser(id);

        return "User Deleted Successfully";
    }
}