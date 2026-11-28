package com.parkgrid.billing.service;

import java.time.Duration;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.parkgrid.billing.dto.AllocationResponse;
import com.parkgrid.billing.dto.BookingResponse;
import com.parkgrid.billing.dto.ParkingSlotResponse;
import com.parkgrid.billing.entity.Billing;
import com.parkgrid.billing.repository.BillingRepository;

@Service
public class BillingService {

    private final BillingRepository repository;
    private final RestTemplate restTemplate;

    public BillingService(
            BillingRepository repository,
            RestTemplate restTemplate) {

        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public Billing createBilling(Billing billing) {
        return repository.save(billing);
    }

    public Billing createDynamicBilling(
            Long bookingId,
            String paymentMethod) {

        // 1. Get booking from Booking Service
        BookingResponse booking =
                restTemplate.getForObject(
                        "http://BOOKING-SERVICE/api/bookings/"
                                + bookingId,
                        BookingResponse.class
                );

        if (booking == null) {
            throw new RuntimeException("Booking not found");
        }

        // 2. Get allocation
        AllocationResponse allocation =
                restTemplate.getForObject(
                        "http://ALLOCATION-SERVICE/api/allocations/"
                                + booking.getAllocationId(),
                        AllocationResponse.class
                );

        if (allocation == null) {
            throw new RuntimeException("Allocation not found");
        }

        // 3. Get parking slot
        ParkingSlotResponse slot =
                restTemplate.getForObject(
                        "http://PARKING-SERVICE/api/parking/slots/"
                                + allocation.getParkingSlotId(),
                        ParkingSlotResponse.class
                );

        if (slot == null) {
            throw new RuntimeException("Parking slot not found");
        }

        // 4. Calculate duration
        LocalTime start =
                LocalTime.parse(booking.getStartTime());

        LocalTime end =
                LocalTime.parse(booking.getEndTime());

        long minutes =
                Duration.between(start, end).toMinutes();

        if (minutes <= 0) {
            throw new RuntimeException(
                    "End time must be after start time");
        }

        // Charge for partial hours as a full hour
        long hours =
                (long) Math.ceil(minutes / 60.0);

        // 5. Calculate amount
        double amount =
                hours * slot.getRatePerHour();

        // 6. Create billing
        Billing billing = new Billing(
                booking.getUserId(),
                bookingId,
                amount,
                paymentMethod,
                "PENDING"
        );

        return repository.save(billing);
    }

    public List<Billing> getAllBillings() {
        return repository.findAll();
    }

    public Billing getBilling(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new org.springframework.web.server.ResponseStatusException(
                                org.springframework.http.HttpStatus.NOT_FOUND,
                                "Billing record not found"));
    }
    
 // UPDATE
    public Billing updateBilling(Long id, Billing updatedBilling) {

        Billing existing = getBilling(id);

        existing.setUserId(updatedBilling.getUserId());
        existing.setBookingId(updatedBilling.getBookingId());
        existing.setAmount(updatedBilling.getAmount());
        existing.setPaymentMethod(updatedBilling.getPaymentMethod());
        existing.setPaymentStatus(updatedBilling.getPaymentStatus());

        return repository.save(existing);
    }

    // DELETE
    public void deleteBilling(Long id) {

        Billing existing = getBilling(id);

        repository.delete(existing);
    }
}
