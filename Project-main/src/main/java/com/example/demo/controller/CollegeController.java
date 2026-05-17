package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.College;
import com.example.demo.service.CollegeService;

@RestController
@RequestMapping("/college")
public class CollegeController {

    @Autowired
    public CollegeService cservice;

    
    @PostMapping("/add")
    public College addCollege(@RequestBody College c) {

        return cservice.addCollege(c);
    }

    
    @GetMapping("/all")
    public List<College> getAllColleges() {

        return cservice.getAllColleges();
    }

    
    @GetMapping("/{id}")
    public College getCollegeById(@PathVariable long id) {

        return cservice.getCollegeById(id);
    }

    @PutMapping("/update/{id}")
    public College updateCollege(@PathVariable long id,
                                 @RequestBody College c) {

        return cservice.updateCollege(id, c);
    }
    
    @DeleteMapping("/delete/{id}")
    public String deleteCollege(@PathVariable long id) {

        cservice.deleteCollege(id);

        return "College Deleted Successfully";
    }
}