package com.parkgrid.booking.dto;

public class AllocationResponse {

    private Long id;
    private Long userId;
    private Long parkingSlotId;
    private String vehicleNumber;
    private String status;

    public AllocationResponse() {
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getParkingSlotId() {
        return parkingSlotId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getStatus() {
        return status;
    }
}