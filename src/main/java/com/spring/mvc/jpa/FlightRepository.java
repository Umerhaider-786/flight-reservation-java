package com.spring.mvc.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

// Author: Umer Haider
// Assignment 2: Flight Reservation System
// Date: 25-Oct-25

// -------- Repository interface for Flight entity --------
public interface FlightRepository extends JpaRepository<Flight, Long> {
}
