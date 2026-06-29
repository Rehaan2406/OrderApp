package com.rehaan.OrderApp.controller;

import com.rehaan.OrderApp.dto.CreateCustomerRequest;
import com.rehaan.OrderApp.model.Customer;
import com.rehaan.OrderApp.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(
            CustomerService service) {

        this.service = service;
    }

    @PostMapping
    public Customer createCustomer(
            @Valid @RequestBody
            CreateCustomerRequest request) {

        return service.createCustomer(request);
    }

    @GetMapping
    public List<Customer> getAllCustomers() {

        return service.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Customer getCustomer(
            @PathVariable Long id) {

        return service.getCustomerById(id);
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(
            @PathVariable Long id,
            @Valid @RequestBody
            CreateCustomerRequest request) {

        return service.updateCustomer(
                id,
                request);
    }

    @DeleteMapping("/{id}")
    public void deleteCustomer(
            @PathVariable Long id) {

        service.deleteCustomer(id);
    }
}