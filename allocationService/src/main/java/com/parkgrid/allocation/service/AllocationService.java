package com.parkgrid.allocation.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import com.parkgrid.allocation.dto.ParkingSlotResponse;
import com.parkgrid.allocation.entity.Allocation;
import com.parkgrid.allocation.repository.AllocationRepository;

@Service
public class AllocationService {

    private final AllocationRepository repository;
    private final RestTemplate restTemplate;

    public AllocationService(
            AllocationRepository repository,
            RestTemplate restTemplate) {

        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    // CREATE
    public Allocation createAllocation(Allocation allocation) {
        return repository.save(allocation);
    }

    // READ ALL
    public List<Allocation> getAllAllocations() {
        return repository.findAll();
    }

    // READ BY ID
    public Allocation getAllocation(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Allocation not found"));
    }

    // UPDATE
    public Allocation updateAllocation(
            Long id,
            Allocation updatedAllocation) {

        Allocation existing = getAllocation(id);

        existing.setUserId(updatedAllocation.getUserId());
        existing.setParkingSlotId(updatedAllocation.getParkingSlotId());
        existing.setVehicleNumber(updatedAllocation.getVehicleNumber());
        existing.setStatus(updatedAllocation.getStatus());

        return repository.save(existing);
    }

    // DELETE
    public void deleteAllocation(Long id) {

        Allocation existing = getAllocation(id);

        repository.delete(existing);
    }

    // AUTOMATIC PARKING SLOT ALLOCATION
    public Allocation createAutomaticAllocation(
            Long userId,
            String vehicleNumber) {

        ParkingSlotResponse[] availableSlots =
                restTemplate.getForObject(
                        "http://PARKING-SERVICE/api/parking/slots/available",
                        ParkingSlotResponse[].class
                );

        if (availableSlots == null || availableSlots.length == 0) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "No parking slots are currently available"
            );
        }

        ParkingSlotResponse selectedSlot = availableSlots[0];

        restTemplate.put(
                "http://PARKING-SERVICE/api/parking/slots/"
                        + selectedSlot.getId()
                        + "/status?status=ALLOCATED",
                null
        );

        Allocation allocation = new Allocation(
                userId,
                selectedSlot.getId(),
                vehicleNumber,
                "ALLOCATED"
        );

        return repository.save(allocation);
    }
}
