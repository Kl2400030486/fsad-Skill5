package com.college.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

    @Value("1")
    private int id;

    @Value("Pooja")
    private String name;

    @Value("Female")
    private String gender;

    // 🔥 Autowiring
    @Autowired
    private Certification certification;

    public void display() {
        System.out.println("Student: " + id + " " + name + " " + gender);
        certification.display(); // calling Certification object
    }
}