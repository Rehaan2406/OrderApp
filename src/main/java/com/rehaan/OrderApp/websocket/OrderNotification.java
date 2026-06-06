package com.rehaan.OrderApp.websocket;

public class OrderNotification {

    private Integer orderId;
    private String status;
    private String message;

    public OrderNotification() {
    }

    public OrderNotification(
            Integer orderId,
            String status,
            String message) {

        this.orderId = orderId;
        this.status = status;
        this.message = message;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}