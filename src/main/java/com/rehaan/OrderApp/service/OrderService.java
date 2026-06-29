package com.rehaan.OrderApp.service;

import com.rehaan.OrderApp.dto.AssignDriverRequest;
import com.rehaan.OrderApp.dto.CreateOrderRequest;
import com.rehaan.OrderApp.dto.StatisticsResponse;
import com.rehaan.OrderApp.dto.UpdateOrderRequest;
import com.rehaan.OrderApp.exception.DriverUnavailableException;
import com.rehaan.OrderApp.exception.ResourceNotFoundException;
import com.rehaan.OrderApp.model.Customer;
import com.rehaan.OrderApp.model.Driver;
import com.rehaan.OrderApp.model.Location;
import com.rehaan.OrderApp.model.Order;
import com.rehaan.OrderApp.model.OrderStatus;
import com.rehaan.OrderApp.repository.CustomerRepository;
import com.rehaan.OrderApp.repository.DriverRepository;
import com.rehaan.OrderApp.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    private final CustomerRepository customerRepository;

    private final DriverRepository driverRepository;

    private final DriverService driverService;

    public OrderService(
            OrderRepository orderRepository,
            CustomerRepository customerRepository,
            DriverRepository driverRepository,
            DriverService driverService) {

        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.driverRepository = driverRepository;
        this.driverService = driverService;
    }

    public Order createOrder(
            CreateOrderRequest request) {

        Customer customer =
                customerRepository.findById(
                                request.getCustomerId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Customer not found"));

        Order order = new Order();

        order.setCustomer(customer);

        order.setItemName(
                request.getItemName());

        order.setQuantity(
                request.getQuantity());

        order.setAmount(
                request.getAmount());

        order.setPaid(
                request.isPaid());

        order.setPaymentMethod(
                request.getPaymentMethod());

        order.setRemarks(
                request.getRemarks());

        Location location =
                new Location(
                        request.getCity(),
                        request.getState(),
                        request.getCountry(),
                        request.getPincode());

        order.setLocation(location);

        customer.setTotalOrders(
                customer.getTotalOrders() + 1);

        customerRepository.save(customer);

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {

        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order not found : " + id));
    }

    public Order updateOrder(
            Long id,
            UpdateOrderRequest request) {

        Order order = getOrderById(id);

        if (request.getQuantity() != null) {
            order.setQuantity(
                    request.getQuantity());
        }

        if (request.getAmount() != null) {
            order.setAmount(
                    request.getAmount());
        }

        if (request.getRemarks() != null) {
            order.setRemarks(
                    request.getRemarks());
        }

        if (request.getPaid() != null) {
            order.setPaid(
                    request.getPaid());
        }

        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {

        Order order =
                getOrderById(id);

        orderRepository.delete(order);
    }

    public Order assignDriver(
            Long orderId,
            AssignDriverRequest request) {

        Order order =
                getOrderById(orderId);

        Driver driver =
                driverRepository.findById(
                                request.getDriverId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Driver not found"));

        if (!driver.isAvailable()) {

            throw new DriverUnavailableException(
                    "Driver is currently busy");
        }

        driver.assignOrder();

        driverRepository.save(driver);

        order.setDriver(driver);

        return orderRepository.save(order);
    }

    public Order autoAssignDriver(
            Long orderId) {

        Order order =
                getOrderById(orderId);

        Driver driver =
                driverService.findAvailableDriver();

        driver.assignOrder();

        driverRepository.save(driver);

        order.setDriver(driver);

        return orderRepository.save(order);
    }

    public Order pickupOrder(Long id) {

        Order order =
                getOrderById(id);

        order.pickup();

        return orderRepository.save(order);
    }

    public Order deliverOrder(Long id) {

        Order order =
                getOrderById(id);

        order.deliver();

        Driver driver =
                order.getDriver();

        if (driver != null) {

            driver.completeOrder();

            driverRepository.save(driver);
        }

        return orderRepository.save(order);
    }

    public List<Order> findByStatus(
            OrderStatus status) {

        return orderRepository
                .findByStatus(status);
    }

    public List<Order> findByCustomerName(
            String customerName) {

        return orderRepository
                .findByCustomer_Name(
                        customerName);
    }

    public StatisticsResponse getStatistics() {

        StatisticsResponse response =
                new StatisticsResponse();

        response.setTotalOrders(
                orderRepository.count());

        response.setDeliveredOrders(
                orderRepository.findByStatus(
                        OrderStatus.DELIVERED).size());

        response.setCancelledOrders(
                orderRepository.findByStatus(
                        OrderStatus.CANCELLED).size());

        response.setPendingOrders(
                orderRepository.count()
                        - response.getDeliveredOrders()
                        - response.getCancelledOrders());

        return response;
    }
}
