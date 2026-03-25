package com.spring.mvc.jpa;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

// Author: Umer Haider
// Assignment 2: Flight Reservation System
// Date: 25-Oct-25

// -------- Reservation Entity --------
// Represents a booking made by a passenger for a specific flight
// Contains information about booking date, number of passengers, total price, and status
@Entity
@Table(name = "Reservation")
public class Reservation {

    // Primary key: Unique ID for each reservation
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reservation_id")
    private Long reservationId;

    // Many reservations can belong to one passenger
    @ManyToOne
    @JoinColumn(name = "passenger_id", nullable = false)
    @NotNull(message = "Passenger is required")
    private Passenger passenger;

    // Many reservations can belong to one flight
    @ManyToOne
    @JoinColumn(name = "flight_id", nullable = false)
    @NotNull(message = "Flight is required")
    private Flight flight;

    // Date and time when the reservation was made
    @Column(name = "booking_date")
    @NotNull(message = "Booking date is required")
    private LocalDateTime bookingDate;

    // Number of passengers included in this reservation
    @Column(name = "no_of_passengers")
    private int noOfPassengers;

    // Total price calculated for all passengers in this reservation
    @Column(name = "total_price")
    private double totalPrice;

    // Status of the reservation (e.g., CONFIRMED, CANCELLED)
    @Column(name = "status")
    private String status;

    // Default constructor
    public Reservation() {}

    // Parameterized constructor to create a reservation object
    public Reservation(Passenger passenger, Flight flight, LocalDateTime bookingDate,
                       int noOfPassengers, double totalPrice, String status) {
        this.passenger = passenger;
        this.flight = flight;
        this.bookingDate = bookingDate;
        this.noOfPassengers = noOfPassengers;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    // -------- Getters and Setters --------
    public Long getReservationId() { return reservationId; }
    public void setReservationId(Long reservationId) { this.reservationId = reservationId; }

    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }

    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }

    public LocalDateTime getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDateTime bookingDate) { this.bookingDate = bookingDate; }

    public int getNoOfPassengers() { return noOfPassengers; }
    public void setNoOfPassengers(int noOfPassengers) { this.noOfPassengers = noOfPassengers; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
