package com.parkgrid.billing.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parkgrid.billing.entity.Billing;

public interface BillingRepository
        extends JpaRepository<Billing, Long> {
}