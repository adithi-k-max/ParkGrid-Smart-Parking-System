package com.parkgrid.allocation.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.parkgrid.allocation.entity.Allocation;
import com.parkgrid.allocation.service.AllocationService;

@RestController
@RequestMapping("/api/allocations")
public class AllocationController {

    private final AllocationService service;

    public AllocationController(AllocationService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public Allocation createAllocation(
            @RequestBody Allocation allocation) {

        return service.createAllocation(allocation);
    }

    // AUTOMATIC ALLOCATION
    @PostMapping("/auto")
    public Allocation createAutomaticAllocation(
            @RequestParam Long userId,
            @RequestParam String vehicleNumber) {

        return service.createAutomaticAllocation(
                userId,
                vehicleNumber
        );
    }

    // READ ALL
    @GetMapping
    public List<Allocation> getAllAllocations() {
        return service.getAllAllocations();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Allocation getAllocation(@PathVariable Long id) {
        return service.getAllocation(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Allocation updateAllocation(
            @PathVariable Long id,
            @RequestBody Allocation allocation) {

        return service.updateAllocation(id, allocation);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteAllocation(@PathVariable Long id) {

        service.deleteAllocation(id);

        return "Allocation deleted successfully";
    }
}

