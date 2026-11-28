package com.parkgrid.booking.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.parkgrid.booking.entity.Booking;
import com.parkgrid.booking.repository.BookingRepository;

@Service
public class BookingService {

    private final BookingRepository repository;

    public BookingService(BookingRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public Booking createBooking(Booking booking) {
        return repository.save(booking);
    }

    // READ ALL
    public List<Booking> getAllBookings() {
        return repository.findAll();
    }

    // READ BY ID
    public Booking getBooking(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Booking not found"
                    )
                );
    }

    // UPDATE
    public Booking updateBooking(Long id, Booking updatedBooking) {

        Booking existing = getBooking(id);

        existing.setUserId(updatedBooking.getUserId());
        existing.setAllocationId(updatedBooking.getAllocationId());
        existing.setBookingDate(updatedBooking.getBookingDate());
        existing.setStartTime(updatedBooking.getStartTime());
        existing.setEndTime(updatedBooking.getEndTime());
        existing.setStatus(updatedBooking.getStatus());

        return repository.save(existing);
    }

    // DELETE
    public void deleteBooking(Long id) {
        Booking existing = getBooking(id);
        repository.delete(existing);
    }

}