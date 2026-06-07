package com.ambeed.springbootapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Springbootapp {

    public static void main(String[] args) {
        SpringApplication.run(Springbootapp.class, args);
        System.out.println("✅ Student Management System is Running on http://localhost:8080");
    }
}