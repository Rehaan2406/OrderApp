package com.rehaan.OrderApp.controller;

import com.rehaan.OrderApp.dto.CreateDriverRequest;
import com.rehaan.OrderApp.model.Driver;
import com.rehaan.OrderApp.service.DriverService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/drivers")
public class DriverController {

    private final DriverService service;

    public DriverController(
            DriverService service) {

        this.service = service;
    }

    @PostMapping
    public Driver createDriver(
            @Valid @RequestBody
            CreateDriverRequest request) {

        return service.createDriver(request);
    }

    @GetMapping
    public List<Driver> getAllDrivers() {

        return service.getAllDrivers();
    }

    @GetMapping("/{id}")
    public Driver getDriver(
            @PathVariable Long id) {

        return service.getDriverById(id);
    }

    @PutMapping("/{id}")
    public Driver updateDriver(
            @PathVariable Long id,
            @Valid @RequestBody
            CreateDriverRequest request) {

        return service.updateDriver(
                id,
                request);
    }

    @DeleteMapping("/{id}")
    public void deleteDriver(
            @PathVariable Long id) {

        service.deleteDriver(id);
    }
}