package com.rehaan.OrderApp.dto;

import com.rehaan.OrderApp.model.OrderStatus;

public class OrderResponse {

    private Long orderId;

    private String customerName;

    private String driverName;

    private String itemName;

    private double amount;

    private OrderStatus status;

    public Long getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getDriverName() {
        return driverName;
    }

    public String getItemName() {
        return itemName;
    }

    public double getAmount() {
        return amount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}