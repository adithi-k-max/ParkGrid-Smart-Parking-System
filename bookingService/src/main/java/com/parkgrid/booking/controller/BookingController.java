package com.parkgrid.booking.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.parkgrid.booking.entity.Booking;
import com.parkgrid.booking.service.BookingService;
import org.springframework.beans.factory.annotation.Value;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public Booking createBooking(@RequestBody Booking booking) {
        return service.createBooking(booking);
    }

    // READ ALL
    @GetMapping
    public List<Booking> getAllBookings() {
        return service.getAllBookings();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Booking getBooking(@PathVariable Long id) {
        return service.getBooking(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Booking updateBooking(
            @PathVariable Long id,
            @RequestBody Booking booking) {
        return service.updateBooking(id, booking);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteBooking(@PathVariable Long id) {
        service.deleteBooking(id);
        return "Booking deleted successfully";
    }
    
    @GetMapping("/instance")
    public String getInstance(
            @Value("${server.port}") String port) {
        return "Request handled by Booking Service instance on port: " + port;
    }
}

