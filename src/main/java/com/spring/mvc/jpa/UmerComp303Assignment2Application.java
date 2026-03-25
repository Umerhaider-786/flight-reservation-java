package com.spring.mvc.jpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Author: Umer Haider
// Assignment 2: Flight Reservation System
// Date: 25-Oct-25

// -------- Main Spring Boot Application Class --------
@SpringBootApplication
public class UmerComp303Assignment2Application {

    // Entry point of the Spring Boot application
    public static void main(String[] args) {
        // Launches the application, starting embedded Tomcat server
        SpringApplication.run(UmerComp303Assignment2Application.class, args);

        // Console message to indicate successful startup
        System.out.println("Flight Reservation System is running...");
    }
}
