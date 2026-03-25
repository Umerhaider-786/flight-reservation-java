package com.spring.mvc.jpa;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

// Author: Umer Haider
// Assignment 2: Flight Reservation System
// Date: 25-Oct-25

// -------- Repository interface for Reservation entity --------
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // Fetch all reservations for a specific passenger
    // Used to display reservations only for the logged-in passenger
    List<Reservation> findByPassenger(Passenger passenger);
}
