package com.spring.mvc.jpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

// Author: Umer Haider
// Assignment 2: Flight Reservation System
// Date: 25-Oct-25

// -------- PassengerController --------
// Handles all passenger-related web requests: sign up, sign in, profile update
@Controller
@RequestMapping("/passenger")
public class PassengerController {

    // Injecting PassengerRepository to interact with database
    @Autowired
    private PassengerRepository passengerRepository;

    // ---- Home Page (Index) ----
    // Maps to "/" and shows the main page with Sign In & Sign Up options
    @GetMapping("/")
    public String index() {
        return "index"; // returns index.html
    }

    // ---- Sign Up Page ----
    // GET request to show signup form
    @GetMapping("/passenger-add")
    public String signupForm(Model model) {
        model.addAttribute("passenger", new Passenger()); // empty form object
        return "passenger-add"; // returns passenger-add.html
    }

    // POST request to register a new passenger
    @PostMapping("/passenger-add")
    public String registerPassenger(@ModelAttribute Passenger passenger, Model model) {
        // Check if username already exists in DB
    	System.out.print("test:" + passenger.getFirstname());
    	System.out.print("test:" + passenger.getUsername());
        Passenger existing = passengerRepository.findByUsername(passenger.getUsername());
        if (existing != null) {
            model.addAttribute("error", "Username already exists. Please choose another.");
            model.addAttribute("passenger", passenger); // keep entered data
            return "passenger-add"; // stay on signup page with error
        }

        // Save new passenger to DB
        passengerRepository.save(passenger);

        // Show success message and reset form
        model.addAttribute("success", "Registered successfully! You can now sign in.");
        model.addAttribute("passenger", new Passenger());
        return "passenger-add"; // stay on signup page
    }

    // ---- Profile Page (Edit Passenger Info) ----
    @GetMapping("/passenger-edit")
    public String profilePage(HttpSession session, Model model) {
        // Retrieve logged-in passenger from session
        Passenger passenger = (Passenger) session.getAttribute("loggedInPassenger");
        if (passenger == null) return "redirect:/signin"; // redirect if not logged in

        model.addAttribute("passenger", passenger); // populate form with current info
        return "passenger-edit"; // returns passenger-edit.html
    }

    // POST request to update passenger profile
    @PostMapping("/update")
    public String updateProfile(@ModelAttribute Passenger passenger, HttpSession session, Model model) {
        Passenger loggedIn = (Passenger) session.getAttribute("loggedInPassenger");
        if (loggedIn == null) return "redirect:/passenger/signin"; // not logged in

        // Update passenger fields
        loggedIn.setFirstname(passenger.getFirstname());
        loggedIn.setLastname(passenger.getLastname());
        loggedIn.setAddress(passenger.getAddress());
        loggedIn.setCity(passenger.getCity());
        loggedIn.setPostalCode(passenger.getPostalCode());
        loggedIn.setPassword(passenger.getPassword());

        // Save updated passenger to DB
        passengerRepository.save(loggedIn);

        // Show success message on profile page
        model.addAttribute("passenger", loggedIn);
        model.addAttribute("success", "Profile updated successfully");
        return "passenger-edit"; // profile.html
    }

    // ---- Sign In Page ----
    // GET request to show signin form
    @GetMapping("/signin")
    public String signinForm() {
        return "signin"; // returns signin.html
    }

    // POST request to handle login
    @PostMapping("/signin")
    public String login(@RequestParam String username, @RequestParam String password, Model model,
                        HttpSession session) {
        // Find passenger by username & password
        Passenger passenger = passengerRepository.findByUsernameAndPassword(username, password);
        if (passenger != null) {
            session.setAttribute("loggedInPassenger", passenger); // save passenger in session
            return "redirect:/reservations"; // redirect to reservation page after login
        } else {
            model.addAttribute("error", "Invalid username or password"); // show error
            return "signin"; // return to login page
        }
    }
}
