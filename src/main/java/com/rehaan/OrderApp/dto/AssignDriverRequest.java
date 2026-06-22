package com.rehaan.OrderApp.dto;

import jakarta.validation.constraints.NotNull;

public class AssignDriverRequest {

    @NotNull
    private Long driverId;

    public Long getDriverId() {
        return driverId;
    }

    public void setDriverId(Long driverId) {
        this.driverId = driverId;
    }
}