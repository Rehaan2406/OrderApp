package com.rehaan.OrderApp.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class Driver {

    private String name;
    private String vehicleNumber;

    public Driver() {
    }

    public Driver(
            String name,
            String vehicleNumber) {

        this.name = name;
        this.vehicleNumber = vehicleNumber;
    }

    public String getName() {
        return name;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }
}