package com.rehaan.OrderApp.dto;

public class UpdateOrderRequest {

    private Integer quantity;

    private Double amount;

    private String remarks;

    private Boolean paid;

    public Integer getQuantity() {
        return quantity;
    }

    public Double getAmount() {
        return amount;
    }

    public String getRemarks() {
        return remarks;
    }

    public Boolean getPaid() {
        return paid;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public void setPaid(Boolean paid) {
        this.paid = paid;
    }
}