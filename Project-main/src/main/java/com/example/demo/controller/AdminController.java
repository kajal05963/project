package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Admin;
import com.example.demo.service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    public AdminService aservice;

    
    @PostMapping("/add")
    public Admin addAdmin(@RequestBody Admin a) {

        return aservice.addAdmin(a);
    }

    
    @GetMapping("/all")
    public List<Admin> getAllAdmins() {

        return aservice.getAllAdmins();
    }

    
    @GetMapping("/{id}")
    public Admin getAdminById(@PathVariable long id) {

        return aservice.getAdminById(id);
    }

    
    @PutMapping("/update/{id}")
    public Admin updateAdmin(@PathVariable long id,
                             @RequestBody Admin a) {

        return aservice.updateAdmin(id, a);
    }
    
    @DeleteMapping("/delete/{id}")
    public String deleteAdmin(@PathVariable long id) {

        aservice.deleteAdmin(id);

        return "Admin Deleted Successfully";
    }
}