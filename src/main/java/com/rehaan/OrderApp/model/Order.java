package com.rehaan.OrderApp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    private Integer orderId;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "name",
                    column = @Column(name = "customer_name")),
            @AttributeOverride(name = "email",
                    column = @Column(name = "customer_email")),
            @AttributeOverride(name = "phoneNo",
                    column = @Column(name = "customer_phone")),
            @AttributeOverride(name = "address",
                    column = @Column(name = "customer_address"))
    })
    private Customer customer;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "name",
                    column = @Column(name = "driver_name")),
            @AttributeOverride(name = "vehicleNumber",
                    column = @Column(name = "vehicle_number"))
    })
    private Driver driver;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "city",
                    column = @Column(name = "city")),
            @AttributeOverride(name = "state",
                    column = @Column(name = "state")),
            @AttributeOverride(name = "country",
                    column = @Column(name = "country")),
            @AttributeOverride(name = "pincode",
                    column = @Column(name = "pincode"))
    })
    private Location location;

    private double amount;

    private int quantity;

    private String itemName;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    public Order() {
        this.status = OrderStatus.CREATED;
    }

    public Order(
            Integer orderId,
            Customer customer,
            Location location,
            double amount,
            int quantity,
            String itemName) {

        this.orderId = orderId;
        this.customer = customer;
        this.location = location;
        this.amount = amount;
        this.quantity = quantity;
        this.itemName = itemName;
        this.status = OrderStatus.CREATED;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Driver getDriver() {
        return driver;
    }

    public Location getLocation() {
        return location;
    }

    public double getAmount() {
        return amount;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getItemName() {
        return itemName;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void assignDriver(Driver driver) {
        this.driver = driver;
        this.status = OrderStatus.ASSIGNED;
    }

    public void pickup() {
        if (status != OrderStatus.ASSIGNED) {
            throw new IllegalStateException(
                    "Order must be assigned first");
        }

        status = OrderStatus.PICKED_UP;
    }

    public void deliver() {
        if (status != OrderStatus.PICKED_UP) {
            throw new IllegalStateException(
                    "Order must be picked up first");
        }

        status = OrderStatus.DELIVERED;
    }
}