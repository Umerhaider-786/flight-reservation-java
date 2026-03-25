package com.spring.mvc.jpa;

import java.time.LocalDate;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

// Author: Umer Haider
// Assignment 2: Flight Reservation System
// Date: 25-Oct-25

// -------- Controller for handling Reservation-related operations --------
@Controller
@RequestMapping("/reservations")
public class ReservationController {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private PassengerRepository passengerRepository;

    @Autowired
    private FlightRepository flightRepository;

    // ---- List all reservations for the logged-in passenger ----
    @GetMapping
    public String listReservations(HttpSession session, Model model) {
        Passenger passenger = (Passenger) session.getAttribute("loggedInPassenger");
        if (passenger == null) {
            return "redirect:/passenger/signin"; // redirect if not logged in
        }
        // fetch reservations filtered by logged-in passenger
        model.addAttribute("reservations", reservationRepository.findByPassenger(passenger));
        return "reservations";
    }

    // ---- Display form to add a new reservation ----
    @GetMapping("/add")
    public String addReservationForm(HttpSession session, Model model) {
        Passenger passenger = (Passenger) session.getAttribute("loggedInPassenger");
        if (passenger == null) return "redirect:/passenger/signin";

        // pass all available flights to the form
        model.addAttribute("flights", flightRepository.findAll());
        model.addAttribute("reservation", new Reservation());
        return "reservation-add";
    }

    // ---- Handle submission of a new reservation ----
    @PostMapping("/add")
    public String addReservation(@ModelAttribute Reservation reservation, HttpSession session) {
        Passenger passenger = (Passenger) session.getAttribute("loggedInPassenger");
        if (passenger == null) return "redirect:/passenger/signin";

        // fetch the selected flight
        Long flightId = reservation.getFlight().getFlightId();
        Flight flight = flightRepository.findById(flightId).orElseThrow();

        // set reservation details
        reservation.setPassenger(passenger);
        reservation.setFlight(flight);
        reservation.setBookingDate(LocalDateTime.now());
        reservation.setTotalPrice(reservation.getNoOfPassengers() * flight.getPrice());
        reservation.setStatus("Booked");

        // save reservation to database
        reservationRepository.save(reservation);
        return "redirect:/reservations/payment/" + reservation.getReservationId();
    }

    // ---- Display payment page for a reservation ----
    @GetMapping("/payment/{id}")
    public String paymentPage(@PathVariable Long id, Model model) {
        Reservation reservation = reservationRepository.findById(id).orElseThrow();
        model.addAttribute("reservation", reservation);
        return "payment-form";
    }

    // ---- Confirm payment for a reservation ----
    @PostMapping("/payment/confirm/{id}")
    public String confirmPayment(@PathVariable Long id, Model model) {
        Reservation reservation = reservationRepository.findById(id).orElseThrow();
        reservation.setStatus("Completed"); // mark as paid
        reservationRepository.save(reservation);

        model.addAttribute("message", "Payment successful! Reservation confirmed.");
        return "payment-success";
    }

    // ---- Display form to edit an existing reservation ----
    @GetMapping("/edit/{id}")
    public String editReservation(@PathVariable Long id, Model model) {
        Reservation reservation = reservationRepository.findById(id).orElseThrow();
        model.addAttribute("reservation", reservation);
        model.addAttribute("flights", flightRepository.findAll());
        return "reservation-edit";
    }

    // ---- Handle updating of an existing reservation ----
    @PostMapping("/update/{id}")
    public String updateReservation(@PathVariable Long id, @ModelAttribute Reservation updated) {
        Reservation reservation = reservationRepository.findById(id).orElseThrow();

        // update flight and calculate new total price
        Long flightId = updated.getFlight().getFlightId();
        Flight flight = flightRepository.findById(flightId).orElseThrow();

        reservation.setFlight(flight);
        reservation.setNoOfPassengers(updated.getNoOfPassengers());
        reservation.setTotalPrice(updated.getNoOfPassengers() * flight.getPrice());

        reservationRepository.save(reservation);
        return "redirect:/reservations";
    }

    // ---- Cancel a reservation if allowed ----
    @GetMapping("/cancel/{id}")
    public String cancelReservation(@PathVariable Long id, Model model) {
        Reservation reservation = reservationRepository.findById(id).orElseThrow();

        // cancellation not allowed within 10 days of flight departure
        LocalDate departureDate = reservation.getFlight().getDepartureTime().toLocalDate();
        if (LocalDate.now().plusDays(10).isAfter(departureDate)) {
            model.addAttribute("error", "Cancellation not allowed within 10 days of departure.");
            return "redirect:/reservations";
        }

        reservation.setStatus("Cancelled");
        reservationRepository.save(reservation);
        return "redirect:/reservations";
    }
}
