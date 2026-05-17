package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Certificate;
import com.example.demo.service.CertificateService;

@RestController
@RequestMapping("/certificate")
public class CertificateController {

    @Autowired
    public CertificateService cservice;

    
    @PostMapping("/add")
    public Certificate addCertificate(@RequestBody Certificate c) {

        return cservice.addCertificate(c);
    }

    
    @GetMapping("/all")
    public List<Certificate> getAllCertificates() {

        return cservice.getAllCertificates();
    }

    
    @GetMapping("/{id}")
    public Certificate getCertificateById(@PathVariable long id) {

        return cservice.getCertificateById(id);
    }

    
    @PutMapping("/update/{id}")
    public Certificate updateCertificate(@PathVariable long id,
                                         @RequestBody Certificate c) {

        return cservice.updateCertificate(id, c);
    }
    
    @DeleteMapping("/delete/{id}")
    public String deleteCertificate(@PathVariable long id) {

        cservice.deleteCertificate(id);

        return "Certificate Deleted Successfully";
    }
}