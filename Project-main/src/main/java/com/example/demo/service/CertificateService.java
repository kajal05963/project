package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Certificate;
import com.example.demo.repository.CertificateRepository;

@Service
public class CertificateService {

    @Autowired
    public CertificateRepository crepo;

    
    public Certificate addCertificate(Certificate cer) {

        return crepo.save(cer);
    }

    
    public List<Certificate> getAllCertificates() {

        return crepo.findAll();
    }

    
    public Certificate getCertificateById(long id) {

        return crepo.findById(id).orElse(null);
    }

    
    public Certificate updateCertificate(long id, Certificate cer) {

        Certificate c = crepo.findById(id).orElse(null);

        if(c != null) {

            c.setYear(cer.getYear());
            c.setCollege(cer.getCollege());

            return crepo.save(c);
        }

        return null;
    }
    
    public void deleteCertificate(long id) {

        crepo.deleteById(id);
    }
}