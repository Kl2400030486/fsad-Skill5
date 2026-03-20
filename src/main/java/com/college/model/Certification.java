package com.college.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Certification {

    @Value("C101")
    private String id;

    @Value("Java Full Stack")
    private String name;

    @Value("2026-03-20")
    private String dateOfCompletion;

    public void display() {
        System.out.println("Certification: " + id + " " + name + " " + dateOfCompletion);
    }
}