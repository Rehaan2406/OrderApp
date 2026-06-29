package com.rehaan.OrderApp.controller;

import com.rehaan.OrderApp.dto.*;
import com.rehaan.OrderApp.model.Order;
import com.rehaan.OrderApp.model.OrderStatus;
import com.rehaan.OrderApp.service.OrderService;
import com.rehaan.OrderApp.websocket.OrderNotificationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    private final OrderNotificationService notificationService;

    public OrderController(
            OrderService service,
            OrderNotificationService notificationService) {

        this.service = service;
        this.notificationService =
                notificationService;
    }

    @PostMapping
    public Order createOrder(
            @Valid @RequestBody
            CreateOrderRequest request) {

        Order order =
                service.createOrder(request);

        notificationService.sendOrderUpdate(
                "Order "
                        + order.getOrderId()
                        + " Created");

        return order;
    }

    @GetMapping
    public List<Order> getAllOrders() {

        return service.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getOrder(
            @PathVariable Long id) {

        return service.getOrderById(id);
    }

    @PutMapping("/{id}")
    public Order updateOrder(
            @PathVariable Long id,
            @RequestBody
            UpdateOrderRequest request) {

        return service.updateOrder(
                id,
                request);
    }

    @DeleteMapping("/{id}")
    public void deleteOrder(
            @PathVariable Long id) {

        service.deleteOrder(id);
    }

    @PutMapping("/{id}/assign")
    public Order assignDriver(
            @PathVariable Long id,
            @RequestBody
            AssignDriverRequest request) {

        Order order =
                service.assignDriver(
                        id,
                        request);

        notificationService.sendOrderUpdate(
                "Order "
                        + id
                        + " Assigned");

        return order;
    }

    @PutMapping("/{id}/auto-assign")
    public Order autoAssign(
            @PathVariable Long id) {

        Order order =
                service.autoAssignDriver(id);

        notificationService.sendOrderUpdate(
                "Order "
                        + id
                        + " Auto Assigned");

        return order;
    }

    @PutMapping("/{id}/pickup")
    public Order pickupOrder(
            @PathVariable Long id) {

        Order order =
                service.pickupOrder(id);

        notificationService.sendOrderUpdate(
                "Order "
                        + id
                        + " Picked Up");

        return order;
    }

    @PutMapping("/{id}/deliver")
    public Order deliverOrder(
            @PathVariable Long id) {

        Order order =
                service.deliverOrder(id);

        notificationService.sendOrderUpdate(
                "Order "
                        + id
                        + " Delivered");

        return order;
    }

    @GetMapping("/status/{status}")
    public List<Order> findByStatus(
            @PathVariable
            OrderStatus status) {

        return service.findByStatus(
                status);
    }

    @GetMapping("/customer/{name}")
    public List<Order> findByCustomer(
            @PathVariable String name) {

        return service.findByCustomerName(
                name);
    }

    @GetMapping("/stats")
    public StatisticsResponse statistics() {

        return service.getStatistics();
    }
}