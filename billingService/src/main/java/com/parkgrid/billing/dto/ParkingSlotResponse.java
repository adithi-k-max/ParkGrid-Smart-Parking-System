package com.parkgrid.billing.dto;

public class ParkingSlotResponse {

    private Long id;
    private String slotNumber;
    private Double ratePerHour;
    private String status;
    private String zone;

    public ParkingSlotResponse() {
    }

    public Long getId() {
        return id;
    }

    public String getSlotNumber() {
        return slotNumber;
    }

    public Double getRatePerHour() {
        return ratePerHour;
    }

    public String getStatus() {
        return status;
    }

    public String getZone() {
        return zone;
    }
}