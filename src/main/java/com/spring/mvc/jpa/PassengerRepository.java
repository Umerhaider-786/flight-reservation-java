package com.spring.mvc.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

// Author: Umer Haider
// Assignment 2: Flight Reservation System
// Date: 25-Oct-25

// -------- PassengerRepository --------
public interface PassengerRepository extends JpaRepository<Passenger, Long> {

    // Custom query method to find a passenger by username and password
    // Used for login authentication
    Passenger findByUsernameAndPassword(String username, String password);

    // Custom query method to find a passenger by username
    // Used to check for duplicate usernames during registration
    Passenger findByUsername(String username);
}
