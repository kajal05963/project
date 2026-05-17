package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Admin;
import com.example.demo.repository.AdminRepository;

@Service
public class AdminService {

    @Autowired
    public AdminRepository arepo;

    
    public Admin addAdmin(Admin a) {

        return arepo.save(a);
    }

    
    public List<Admin> getAllAdmins() {

        return arepo.findAll();
    }

    
    public Admin getAdminById(long id) {

        return arepo.findById(id).orElse(null);
    }

    public Admin updateAdmin(long id, Admin a) {

        Admin ad = arepo.findById(id).orElse(null);

        if(ad != null) {

            ad.setName(a.getName());
            ad.setPassword(a.getPassword());
            ad.setUser(a.getUser());

            return arepo.save(ad);
        }

        return null;
    }
    
    public void deleteAdmin(long id) {

        arepo.deleteById(id);
    }
}