package com.spring.mvc.jpa;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

// Author: Umer Haider
// Assignment 2: Flight Reservation System
// Date: 25-Oct-25

// -------- Entity Class for Flight --------
@Entity
@Table(name = "Flight") // Maps this class to the "Flight" table in the database
public class Flight {

    // -------- Primary Key --------
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-generates the ID value
    @Column(name = "flight_id")
    private Long flightId; // Unique identifier for each flight

    // -------- Flight Details --------
    @NotBlank(message = "Airline name is required")
    @Size(min = 3, max = 50, message = "Airline name must be between 3 and 50 characters")
    @Column(name = "airline_name", nullable = false)
    private String airlineName; // Name of the airline, cannot be null

    @NotNull(message = "Departure time is required")
    @Column(name = "departure_time")
    private LocalDateTime departureTime; // Departure date and time of the flight

    @NotNull(message = "Arrival time is required")
    @Column(name = "arrival_time")
    private LocalDateTime arrivalTime; // Arrival date and time of the flight

    @NotBlank(message = "Origin is required")
    @Size(min = 3, max = 50, message = "Origin must be between 3 and 50 characters")
    @Column(name = "origin")
    private String origin; // Origin city/airport of the flight

    @NotBlank(message = "Destination is required")
    @Size(min = 3, max = 50, message = "Destination must be between 3 and 50 characters")
    @Column(name = "destination")
    private String destination; // Destination city/airport of the flight

    @Min(value = 1, message = "Price must be greater than 0")
    @Column(name = "price")
    private double price; // Price of the flight ticket

    // -------- Constructors --------
    public Flight() {} // Default constructor for JPA

    public Flight(String airlineName, LocalDateTime departureTime, LocalDateTime arrivalTime,
                  String origin, String destination, double price) {
        this.airlineName = airlineName;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.origin = origin;
        this.destination = destination;
        this.price = price;
    }

    // -------- Getters and Setters --------
    public Long getFlightId() { return flightId; }
    public void setFlightId(Long flightId) { this.flightId = flightId; }

    public String getAirlineName() { return airlineName; }
    public void setAirlineName(String airlineName) { this.airlineName = airlineName; }

    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }

    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
