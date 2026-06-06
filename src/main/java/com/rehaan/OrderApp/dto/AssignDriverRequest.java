package com.rehaan.OrderApp.dto;

import jakarta.validation.constraints.NotBlank;

public class AssignDriverRequest {

    @NotBlank
    private String driverName;

    @NotBlank
    private String vehicleNumber;

    public AssignDriverRequest() {
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(
            String driverName) {
        this.driverName = driverName;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(
            String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }
}