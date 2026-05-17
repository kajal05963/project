package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    public StudentRepository srepo;

    
    // Insert
    public Student addStudent(Student stu) {

        return srepo.save(stu);
    }

    
    // Fetch All
    public List<Student> getAllStudents() {

        return srepo.findAll();
    }

    
    // Fetch By Id
    public Student getStudentById(long id) {

        return srepo.findById(id).orElse(null);
    }

    
    // Update
    public Student updateStudent(long id, Student stu) {

        Student s = srepo.findById(id).orElse(null);

        if(s != null) {

            s.setName(stu.getName());
            s.setRoll(stu.getRoll());
            s.setQualification(stu.getQualification());
            s.setCourse(stu.getCourse());
            s.setYear(stu.getYear());
            s.setHallTicketNo(stu.getHallTicketNo());
            s.setCollege(stu.getCollege());
            s.setCertificate(stu.getCertificate());

            return srepo.save(s);
        }

        return null;
    }

    
    // Delete
    public void deleteStudent(long id) {

        srepo.deleteById(id);
    }
}