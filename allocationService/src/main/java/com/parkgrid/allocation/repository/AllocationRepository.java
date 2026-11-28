package com.parkgrid.allocation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parkgrid.allocation.entity.Allocation;

public interface AllocationRepository
        extends JpaRepository<Allocation, Long> {
}