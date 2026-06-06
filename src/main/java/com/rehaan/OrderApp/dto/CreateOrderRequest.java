package com.rehaan.OrderApp.dto;

import jakarta.validation.constraints.*;

public class CreateOrderRequest {

    @NotNull
    private Integer orderId;

    @NotBlank
    private String customerName;

    @NotBlank
    private String customerEmail;

    @NotBlank
    private String customerPhone;

    @NotBlank
    private String customerAddress;

    @NotBlank
    private String itemName;

    @Positive
    private int quantity;

    @Positive
    private double amount;

    @NotBlank
    private String city;

    @NotBlank
    private String state;

    @NotBlank
    private String country;

    @NotBlank
    private String pincode;

    public CreateOrderRequest() {
    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(
            String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(
            String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(
            String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public void setCustomerAddress(
            String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(
            String itemName) {
        this.itemName = itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(
            int quantity) {
        this.quantity = quantity;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(
            double amount) {
        this.amount = amount;
    }

    public String getCity() {
        return city;
    }

    public void setCity(
            String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(
            String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(
            String country) {
        this.country = country;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(
            String pincode) {
        this.pincode = pincode;
    }
}