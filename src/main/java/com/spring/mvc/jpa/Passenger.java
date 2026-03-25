package com.spring.mvc.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Author: Umer Haider
// Assignment 2: Flight Reservation System
// Date: 25-Oct-25

// -------- Passenger Entity --------
// Represents a passenger in the flight reservation system
// Maps to the "Passenger" table in the database
@Entity
@Table(name = "Passenger")
public class Passenger {

    // Primary key, auto-generated
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "passenger_id")
    private Long passengerId;

    // Unique username, required
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
    @Column(name = "username", unique = true, nullable = false)
    private String username;

    // Password for passenger login, required
    @NotBlank(message = "Password is required")
    @Size(min = 3, max = 50, message = "Password must be between 3 and 50 characters")
    @Column(name = "password", nullable = false)
    private String password;

    // First name of the passenger
    @NotBlank(message = "First name is required")
    @Size(min = 3, max = 50, message = "First name must be between 3 and 50 characters")
    @Column(name = "firstname")
    private String firstname;

    // Last name of the passenger
    @NotBlank(message = "Last name is required")
    @Size(min = 3, max = 50, message = "Last name must be between 3 and 50 characters")
    @Column(name = "lastname")
    private String lastname;

    // Address of the passenger
    @NotBlank(message = "Address is required")
    @Size(min = 3, max = 80, message = "Address must be between 3 and 80 characters")
    @Column(name = "address")
    private String address;

    // City of residence
    @NotBlank(message = "City is required")
    @Size(min = 3, max = 20, message = "City must be between 3 and 20 characters")
    @Column(name = "city")
    private String city;

    // Postal code
    @NotBlank(message = "Postal code is required")
    @Size(min = 3, max = 10, message = "Postal code must be between 3 and 10 characters")
    @Column(name = "postalcode")
    private String postalCode;

    // -------- Constructors --------
    public Passenger() {}  // Default constructor

    // Parameterized constructor for easy object creation
    public Passenger(String username, String password, String firstname, String lastname,
                     String address, String city, String postalCode) {
        this.username = username;
        this.password = password;
        this.firstname = firstname;
        this.lastname = lastname;
        this.address = address;
        this.city = city;
        this.postalCode = postalCode;
    }

    // -------- Getters and Setters --------
    public Long getPassengerId() { return passengerId; }
    public void setPassengerId(Long passengerId) { this.passengerId = passengerId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
}
