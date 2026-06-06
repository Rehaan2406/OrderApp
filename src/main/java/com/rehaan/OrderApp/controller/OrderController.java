package com.rehaan.OrderApp.controller;

import com.rehaan.OrderApp.dto.AssignDriverRequest;
import com.rehaan.OrderApp.dto.CreateOrderRequest;
import com.rehaan.OrderApp.model.Order;
import com.rehaan.OrderApp.service.OrderService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(
            OrderService service) {

        this.service = service;
    }

    @PostMapping
    public Order createOrder(
            @Valid
            @RequestBody
            CreateOrderRequest request) {

        return service.createOrder(request);
    }

    @GetMapping
    public List<Order> getAllOrders() {

        return service.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getOrderById(
            @PathVariable Integer id) {

        return service.getOrderById(id);
    }

    @PutMapping("/{id}/assign")
    public Order assignDriver(
            @PathVariable Integer id,
            @RequestBody AssignDriverRequest request) {

        return service.assignDriver(
                id,
                request
        );
    }

    @PutMapping("/{id}/pickup")
    public Order pickupOrder(
            @PathVariable Integer id) {

        return service.pickupOrder(id);
    }

    @PutMapping("/{id}/deliver")
    public Order deliverOrder(
            @PathVariable Integer id) {

        return service.deliverOrder(id);
    }
}