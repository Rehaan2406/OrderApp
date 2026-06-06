package com.rehaan.OrderApp.service;

import com.rehaan.OrderApp.dto.AssignDriverRequest;
import com.rehaan.OrderApp.dto.CreateOrderRequest;
import com.rehaan.OrderApp.exception.OrderNotFoundException;
import com.rehaan.OrderApp.model.*;
import com.rehaan.OrderApp.repository.OrderRepository;
import com.rehaan.OrderApp.websocket.OrderNotification;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    private final SimpMessagingTemplate messagingTemplate;

    public OrderService(
            OrderRepository repository,
            SimpMessagingTemplate messagingTemplate) {

        this.repository = repository;
        this.messagingTemplate = messagingTemplate;
    }

    public Order createOrder(
            CreateOrderRequest request) {

        Customer customer =
                new Customer(
                        request.getCustomerName(),
                        request.getCustomerEmail(),
                        request.getCustomerPhone(),
                        request.getCustomerAddress()
                );

        Location location =
                new Location(
                        request.getCity(),
                        request.getState(),
                        request.getCountry(),
                        request.getPincode()
                );

        Order order =
                new Order(
                        request.getOrderId(),
                        customer,
                        location,
                        request.getAmount(),
                        request.getQuantity(),
                        request.getItemName()
                );

        Order savedOrder =
                repository.save(order);

        sendNotification(savedOrder);

        return savedOrder;
    }

    public List<Order> getAllOrders() {

        return repository.findAll();
    }

    public Order getOrderById(
            Integer id) {

        return repository.findById(id)
                .orElseThrow(
                        () -> new OrderNotFoundException(id)
                );
    }

    public Order assignDriver(
            Integer id,
            AssignDriverRequest request) {

        Order order =
                getOrderById(id);

        Driver driver =
                new Driver(
                        request.getDriverName(),
                        request.getVehicleNumber()
                );

        order.assignDriver(driver);

        Order updated =
                repository.save(order);

        sendNotification(updated);

        return updated;
    }

    public Order pickupOrder(
            Integer id) {

        Order order =
                getOrderById(id);

        order.pickup();

        Order updated =
                repository.save(order);

        sendNotification(updated);

        return updated;
    }

    public Order deliverOrder(
            Integer id) {

        Order order =
                getOrderById(id);

        order.deliver();

        Order updated =
                repository.save(order);

        sendNotification(updated);

        return updated;
    }

    private void sendNotification(
            Order order) {

        messagingTemplate.convertAndSend(
                "/topic/order-status",
                new OrderNotification(
                        order.getOrderId(),
                        order.getStatus().name(),
                        "Order status updated"
                )
        );

        System.out.println(
                "🔔 Order "
                        + order.getOrderId()
                        + " => "
                        + order.getStatus()
        );
    }
}