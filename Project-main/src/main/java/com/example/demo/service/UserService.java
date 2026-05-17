package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    public UserRepository urepo;

    
    public User addUser(User u) {

        return urepo.save(u);
    }

    
    public List<User> getAllUsers() {

        return urepo.findAll();
    }

    
    public User getUserById(long id) {

        return urepo.findById(id).orElse(null);
    }

    
    public User updateUser(long id, User u) {

        User us = urepo.findById(id).orElse(null);

        if(us != null) {

            us.setName(u.getName());
            us.setType(u.getType());
            us.setPassword(u.getPassword());

            return urepo.save(us);
        }

        return null;
    }
    
    public void deleteUser(long id) {

        urepo.deleteById(id);
    }
}