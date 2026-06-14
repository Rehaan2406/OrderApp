package com.rehaan.OrderApp.service;

import com.rehaan.OrderApp.dto.AssignDriverRequest;
import com.rehaan.OrderApp.dto.CreateOrderRequest;
import com.rehaan.OrderApp.exception.OrderNotFoundException;
import com.rehaan.OrderApp.model.*;
import com.rehaan.OrderApp.repository.OrderRepository;
import com.rehaan.OrderApp.websocket.OrderNotification;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class OrderService {

    private static final Logger logger =
            LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository repository;
    private final SimpMessagingTemplate messagingTemplate;

    public OrderService(
            OrderRepository repository,
            SimpMessagingTemplate messagingTemplate) {

        this.repository = repository;
        this.messagingTemplate = messagingTemplate;
    }

    public Order createOrder(CreateOrderRequest request) {

        logger.info("Creating new order with ID: {}", request.getOrderId());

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

        Order savedOrder = repository.save(order);

        logger.info(
                "Order created successfully. Order ID: {}, Status: {}",
                savedOrder.getOrderId(),
                savedOrder.getStatus()
        );

        sendNotification(savedOrder);

        return savedOrder;
    }

    public List<Order> getAllOrders() {

        logger.info("Fetching all orders");

        List<Order> orders = repository.findAll();

        logger.info("Total orders found: {}", orders.size());

        return orders;
    }

    public Order getOrderById(Integer id) {

        logger.info("Fetching order with ID: {}", id);

        Order order = repository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Order not found with ID: {}", id);
                    return new OrderNotFoundException(id);
                });

        logger.info(
                "Order found. Order ID: {}, Status: {}",
                order.getOrderId(),
                order.getStatus()
        );

        return order;
    }

    public Order assignDriver(
            Integer id,
            AssignDriverRequest request) {

        logger.info(
                "Assigning driver '{}' to order ID: {}",
                request.getDriverName(),
                id
        );

        Order order = getOrderById(id);

        Driver driver =
                new Driver(
                        request.getDriverName(),
                        request.getVehicleNumber()
                );

        order.assignDriver(driver);

        Order updated = repository.save(order);

        logger.info(
                "Driver assigned successfully. Order ID: {}, Driver: {}, Vehicle: {}",
                updated.getOrderId(),
                request.getDriverName(),
                request.getVehicleNumber()
        );

        sendNotification(updated);

        return updated;
    }

    public Order pickupOrder(Integer id) {

        logger.info("Picking up order ID: {}", id);

        Order order = getOrderById(id);

        order.pickup();

        Order updated = repository.save(order);

        logger.info(
                "Order picked up successfully. Order ID: {}, Status: {}",
                updated.getOrderId(),
                updated.getStatus()
        );

        sendNotification(updated);

        return updated;
    }

    public Order deliverOrder(Integer id) {

        logger.info("Delivering order ID: {}", id);

        Order order = getOrderById(id);

        order.deliver();

        Order updated = repository.save(order);

        logger.info(
                "Order delivered successfully. Order ID: {}, Status: {}",
                updated.getOrderId(),
                updated.getStatus()
        );

        sendNotification(updated);

        return updated;
    }

    private void sendNotification(Order order) {

        logger.info(
                "Sending WebSocket notification for Order ID: {}, Status: {}",
                order.getOrderId(),
                order.getStatus()
        );

        messagingTemplate.convertAndSend(
                "/topic/order-status",
                new OrderNotification(
                        order.getOrderId(),
                        order.getStatus().name(),
                        "Order status updated"
                )
        );

        logger.info(
                "Notification sent successfully for Order ID: {}",
                order.getOrderId()
        );
    }
}