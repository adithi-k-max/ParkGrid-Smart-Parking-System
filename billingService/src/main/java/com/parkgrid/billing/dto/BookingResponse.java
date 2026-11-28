package com.parkgrid.billing.dto;

public class BookingResponse {

    private Long id;
    private Long userId;
    private Long allocationId;
    private String startTime;
    private String endTime;
    private String status;

    public BookingResponse() {
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getAllocationId() {
        return allocationId;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public String getStatus() {
        return status;
    }
}