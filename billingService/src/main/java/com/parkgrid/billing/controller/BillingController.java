package com.parkgrid.billing.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.parkgrid.billing.entity.Billing;
import com.parkgrid.billing.service.BillingService;

@RestController
@RequestMapping("/api/billings")
public class BillingController {

    private final BillingService service;

    public BillingController(BillingService service) {
        this.service = service;
    }

    @PostMapping
    public Billing createBilling(
            @RequestBody Billing billing) {
        return service.createBilling(billing);
    }
    
    @PostMapping("/calculate")
    public Billing calculateBilling(
            @RequestParam Long bookingId,
            @RequestParam String paymentMethod) {

        return service.createDynamicBilling(
                bookingId,
                paymentMethod
        );
    }

    @GetMapping
    public List<Billing> getAllBillings() {
        return service.getAllBillings();
    }

    @GetMapping("/{id}")
    public Billing getBilling(@PathVariable Long id) {
        return service.getBilling(id);
    }
    
    @PutMapping("/{id}")
    public Billing updateBilling(
            @PathVariable Long id,
            @RequestBody Billing billing) {

        return service.updateBilling(id, billing);
    }

    @DeleteMapping("/{id}")
    public String deleteBilling(@PathVariable Long id) {

        service.deleteBilling(id);

        return "Billing record deleted successfully";
    }
}