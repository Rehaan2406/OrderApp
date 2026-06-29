package com.rehaan.OrderApp.service;

import com.rehaan.OrderApp.dto.CreateDriverRequest;
import com.rehaan.OrderApp.exception.DriverUnavailableException;
import com.rehaan.OrderApp.exception.ResourceNotFoundException;
import com.rehaan.OrderApp.model.Driver;
import com.rehaan.OrderApp.repository.DriverRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverService {

    private final DriverRepository repository;

    public DriverService(
            DriverRepository repository) {

        this.repository = repository;
    }

    public Driver createDriver(
            CreateDriverRequest request) {

        Driver driver = new Driver();

        driver.setName(request.getName());
        driver.setPhoneNumber(
                request.getPhoneNumber());

        driver.setVehicleNumber(
                request.getVehicleNumber());

        driver.setVehicleType(
                request.getVehicleType());

        driver.setCurrentLocation(
                request.getCurrentLocation());

        return repository.save(driver);
    }

    public List<Driver> getAllDrivers() {
        return repository.findAll();
    }

    public Driver getDriverById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Driver not found : " + id));
    }

    public Driver updateDriver(
            Long id,
            CreateDriverRequest request) {

        Driver driver =
                getDriverById(id);

        driver.setName(request.getName());
        driver.setPhoneNumber(
                request.getPhoneNumber());

        driver.setVehicleNumber(
                request.getVehicleNumber());

        driver.setVehicleType(
                request.getVehicleType());

        driver.setCurrentLocation(
                request.getCurrentLocation());

        return repository.save(driver);
    }

    public void deleteDriver(Long id) {

        Driver driver =
                getDriverById(id);

        repository.delete(driver);
    }

    public Driver findAvailableDriver() {

        List<Driver> drivers =
                repository.findByAvailableTrue();

        if(drivers.isEmpty()) {

            throw new DriverUnavailableException(
                    "No Drivers Available");
        }

        return drivers.get(0);
    }
}