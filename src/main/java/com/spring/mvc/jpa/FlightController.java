package com.spring.mvc.jpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

// Author: Umer Haider
// Assignment 2: Flight Reservation System
// Date: 25-Oct-25

// -------- Controller for managing flights --------
@Controller
@RequestMapping("/flights") // Base URL for all flight-related endpoints
public class FlightController {

    // Injecting FlightRepository to interact with the database
    @Autowired
    private FlightRepository flightRepository;

    // -------- List all flights --------
    @GetMapping
    public String listFlights(Model model) {
        // Add all flights from DB to the model
        model.addAttribute("flights", flightRepository.findAll());
        // Return the view 'flights.html' to display the list
        return "flights";
    }

    // -------- Show add flight form --------
    @GetMapping("/add")
    public String addFlightForm(Model model) {
        // Add a new Flight object to bind form data
        model.addAttribute("flight", new Flight());
        // Return the view 'flight-add.html'
        return "flight-add";
    }

    // -------- Handle add flight form submission --------
    @PostMapping("/add")
    public String addFlight(@ModelAttribute Flight flight, Model model) {

        // Validation: Origin and destination cannot be the same
        if (flight.getOrigin().equalsIgnoreCase(flight.getDestination())) {
            model.addAttribute("error", "Origin and destination cannot be the same.");
            model.addAttribute("flight", flight);
            return "flight-add";
        }

        // Validation: Departure time must be before arrival time
        if (flight.getDepartureTime().isAfter(flight.getArrivalTime())) {
            model.addAttribute("error", "Departure time cannot be greater than arrival time.");
            model.addAttribute("flight", flight);
            return "flight-add";
        }

        // Validation: Departure date cannot be today
        if (flight.getDepartureTime().toLocalDate().isEqual(LocalDateTime.now().toLocalDate())) {
            model.addAttribute("error", "Departure date cannot be today.");
            model.addAttribute("flight", flight);
            return "flight-add";
        }

        // Save the flight to the database if all validations pass
        flightRepository.save(flight);

        // Add success message and reset the form
        model.addAttribute("success", "Flight added successfully!");
        model.addAttribute("flight", new Flight());
        return "flight-add";
    }

    // -------- Show edit flight form --------
    @GetMapping("/edit/{id}")
    public String editFlight(@PathVariable Long id, Model model) {
        // Fetch flight by ID, throw exception if not found
        Flight flight = flightRepository.findById(id).orElseThrow();
        // Add flight to model for form binding
        model.addAttribute("flight", flight);
        return "flight-edit";
    }

    // -------- Handle update flight form submission --------
    @PostMapping("/update")
    public String updateFlight(@ModelAttribute Flight flight, Model model) {

        // Repeating same validations as add
        if (flight.getOrigin().equalsIgnoreCase(flight.getDestination())) {
            model.addAttribute("error", "Origin and destination cannot be the same.");
            model.addAttribute("flight", flight);
            return "flight-edit";
        }

        if (flight.getDepartureTime().isAfter(flight.getArrivalTime())) {
            model.addAttribute("error", "Departure time cannot be greater than arrival time.");
            model.addAttribute("flight", flight);
            return "flight-edit";
        }

        if (flight.getDepartureTime().toLocalDate().isEqual(LocalDateTime.now().toLocalDate())) {
            model.addAttribute("error", "Departure date cannot be today.");
            model.addAttribute("flight", flight);
            return "flight-edit";
        }

        // Save the updated flight to the database
        flightRepository.save(flight);

        // Add success message
        model.addAttribute("success", "Flight updated successfully!");
        return "flight-edit";
    }

    // -------- Delete a flight by ID --------
    @GetMapping("/delete/{id}")
    public String deleteFlight(@PathVariable Long id) {
        // Remove flight from database
        flightRepository.deleteById(id);
        // Redirect back to the flights list
        return "redirect:/flights";
    }
}
