package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.College;
import com.example.demo.repository.CollegeRepository;

@Service
public class CollegeService {

    @Autowired
    public CollegeRepository crepo;

    
    public College addCollege(College col) {

        return crepo.save(col);
    }

    
    public List<College> getAllColleges() {

        return crepo.findAll();
    }

    
    public College getCollegeById(long id) {

        return crepo.findById(id).orElse(null);
    }

    
    public College updateCollege(long id, College col) {

        College c = crepo.findById(id).orElse(null);

        if(c != null) {

            c.setCollegeName(col.getCollegeName());
            c.setLocation(col.getLocation());
            c.setCollegeAdmin(col.getCollegeAdmin());

            return crepo.save(c);
        }

        return null;
    }
    
    public void deleteCollege(long id) {

        crepo.deleteById(id);
    }
}