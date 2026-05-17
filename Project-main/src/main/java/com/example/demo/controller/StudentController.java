package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    public StudentService sservice;

    
    // Insert
    @PostMapping("/add")
    public Student addStudent(@RequestBody Student s) {

        return sservice.addStudent(s);
    }

    
    // Fetch All
    @GetMapping("/all")
    public List<Student> getAllStudents() {

        return sservice.getAllStudents();
    }

    
    // Fetch By Id
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable long id) {

        return sservice.getStudentById(id);
    }

    
    // Update
    @PutMapping("/update/{id}")
    public Student updateStudent(@PathVariable long id,
                                 @RequestBody Student s) {

        return sservice.updateStudent(id, s);
    }
    
    // Delete
    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable long id) {

        sservice.deleteStudent(id);

        return "Student Deleted Successfully";
    }
}