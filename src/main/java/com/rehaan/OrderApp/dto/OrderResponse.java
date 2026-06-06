package com.rehaan.OrderApp.dto;

import com.rehaan.OrderApp.model.OrderStatus;

public class OrderResponse {

    private Integer orderId;
    private String itemName;
    private int quantity;
    private double amount;
    private OrderStatus status;

    public OrderResponse() {
    }

    public OrderResponse(
            Integer orderId,
            String itemName,
            int quantity,
            double amount,
            OrderStatus status) {

        this.orderId = orderId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.amount = amount;
        this.status = status;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getAmount() {
        return amount;
    }

    public OrderStatus getStatus() {
        return status;
    }
}