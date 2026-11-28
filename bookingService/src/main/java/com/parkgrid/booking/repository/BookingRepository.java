package com.parkgrid.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parkgrid.booking.entity.Booking;

public interface BookingRepository
        extends JpaRepository<Booking, Long> {
}