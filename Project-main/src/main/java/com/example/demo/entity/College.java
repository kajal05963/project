package com.example.demo.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table
public class College {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    String collegeName;

    String location;

    Admin collegeAdmin;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Admin getCollegeAdmin() {
        return collegeAdmin;
    }

    public void setCollegeAdmin(Admin collegeAdmin) {
        this.collegeAdmin = collegeAdmin;
    }
}